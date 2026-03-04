package com.vivek.services;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.vivek.Payload.response.PaymentLinkResponse;
import com.vivek.Payload.dto.BookingDTO;
import com.vivek.Payload.dto.UserDTO;
import com.vivek.domain.PaymentMethod;
import com.vivek.modal.PaymentOrder;

public interface PaymentService {

    PaymentLinkResponse createOrder(UserDTO userDTO,
                                    BookingDTO bookingDTO,
                                    PaymentMethod paymentMethod
                                    ) throws RazorpayException, StripeException;

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    PaymentOrder getPaymentOrderByPaymentId(String paymentId);

     PaymentLink createRazorpayPaymentLink(UserDTO userDTO,
                                           Long amount,
                                           Long orderId
                                          ) throws RazorpayException;

    String createStripePaymentLink(UserDTO userDTO,
                                   Long amount,
                                   Long orderId
                                   ) throws StripeException;

    Boolean proceedPayment(PaymentOrder paymentOrder,String paymentId,String paymentLinkId) throws Exception;

}
