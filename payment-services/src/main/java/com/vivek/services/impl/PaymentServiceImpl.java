package com.vivek.services.impl;

import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import com.vivek.Payload.response.PaymentLinkResponse;
import com.vivek.Payload.dto.BookingDTO;
import com.vivek.Payload.dto.UserDTO;
import com.vivek.Repository.PaymentOrderRepository;
import com.vivek.domain.PaymentMethod;
import com.vivek.domain.PaymentOrderStatus;
import com.vivek.modal.PaymentOrder;
import com.vivek.services.PaymentService;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentOrderRepository paymentOrderRepository;

    @Value("${stripe.api.key}")
    private String stripeSecretKey;

    @Value("${razorpay.api.key}")
    private String razorpayApiKey;

    @Value("${razorpay.api.secret}")
    private String razorpayApiSecret;

    @Override
    public PaymentLinkResponse createOrder(UserDTO userDTO,
                                           BookingDTO bookingDTO,
                                           PaymentMethod paymentMethod) throws RazorpayException, StripeException {
        Long amount = (long)bookingDTO.getTotalPrice();

        PaymentOrder order = new PaymentOrder();
        order.setAmount(amount);
        order.setPaymentMethod(paymentMethod);
        order.setBookingId(bookingDTO.getId());
        order.setSalonId(bookingDTO.getSalonId());
        PaymentOrder savedOrder = paymentOrderRepository.save(order);
        PaymentLinkResponse paymentLinkResponse = new PaymentLinkResponse();

            if (paymentMethod == PaymentMethod.RAZORPAY) {
                PaymentLink payment = createRazorpayPaymentLink(userDTO,
                        savedOrder.getAmount(),
                        savedOrder.getId());

                String paymentUrl = payment.get("short_url");
                String paymentUrlId = payment.get("id");
                paymentLinkResponse.setPayment_link_id(paymentUrlId);
                paymentLinkResponse.setPayment_link_url(paymentUrl);

                savedOrder.setPaymentLinkId(paymentUrlId);
                paymentOrderRepository.save(savedOrder);
            }else {
                String paymentUrl = createStripePaymentLink(userDTO,
                        savedOrder.getAmount(),
                        savedOrder.getId());

                paymentLinkResponse.setPayment_link_url(paymentUrl);
            }

            return paymentLinkResponse;

    }


    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {
        PaymentOrder paymentOrder = paymentOrderRepository.findById(id).orElse(null);
        if (paymentOrder == null) {
            throw new Exception("Payment order not found with id: " + id);
        }
        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String paymentId) {
        return paymentOrderRepository.findByPaymentLinkId(paymentId);
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(UserDTO userDTO,
                                                 Long Amount,
                                                 Long orderId) throws RazorpayException {
        Long amount = Amount*100;

        RazorpayClient razorpay = new RazorpayClient(razorpayApiKey, razorpayApiSecret);
        JSONObject paymentLinkRequest = new JSONObject();
        paymentLinkRequest.put("amount", amount);
        paymentLinkRequest.put("currency", "INR");

        JSONObject customer = new JSONObject();
        customer.put("name", userDTO.getFullName());
        customer.put("email", userDTO.getEmail());
        paymentLinkRequest.put("customer", customer);

        JSONObject notify = new JSONObject();
        notify.put("email", true);

        paymentLinkRequest.put("notify", notify);
        paymentLinkRequest.put("remainder_enable", true);

        paymentLinkRequest.put("callback_url", "https://localhost:8080/payment-success/"+orderId);
        paymentLinkRequest.put("callback_method", "get");

        return razorpay.paymentLink.create(paymentLinkRequest);






    }

    @Override
    public String createStripePaymentLink(UserDTO userDTO, Long amount, Long orderId) throws StripeException {
        Stripe.apiKey = stripeSecretKey;

        SessionCreateParams params = SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("https://localhost:8080/payment-success/"+orderId)
                .setCancelUrl("https://localhost:8080/payment-cancelled/"+orderId)
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setQuantity(1L)
                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                                .setCurrency("usd")
                                .setUnitAmount(amount * 100) // Stripe expects amount in cents
                                .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                        .setName("Salon Booking Payment")
                                        .build())
                                .build())
                        .build())
                .build();
        Session session = Session.create(params);
        return session.getUrl();
    }

    @Override
    public Boolean proceedPayment(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws Exception {
        if(paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)){
            if(paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)){
                RazorpayClient razorpay = new RazorpayClient(razorpayApiKey, razorpayApiSecret);
                Payment payment = razorpay.payments.fetch(paymentId);
                Integer ammount = payment.get("ammount");
                String status = payment.get("status");

                if(status.equals("captured")){
                    //produce kafka event
                    paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                    paymentOrderRepository.save(paymentOrder);
                    return true;
                }
                return false;
            }
            else {
                //stripe payment verification logic
                //produce kafka event
                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                paymentOrderRepository.save(paymentOrder);
                return true;
            }
        }
        return false;
    }
}
