package com.vivek.Controller;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.vivek.Payload.dto.BookingDTO;
import com.vivek.Payload.dto.UserDTO;
import com.vivek.Payload.response.PaymentLinkResponse;
import com.vivek.domain.PaymentMethod;
import com.vivek.modal.PaymentOrder;
import com.vivek.services.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
            @RequestBody BookingDTO bookingDTO,
            @RequestParam PaymentMethod paymentMethod
            ) throws StripeException, RazorpayException {
        UserDTO user = new UserDTO();
        user.setFullName("vivek");
        user.setEmail("vivek@gmail.com");
        user.setId(1L);

        PaymentLinkResponse res = paymentService.createOrder(user, bookingDTO, paymentMethod);
        return ResponseEntity.ok(res);

    }

    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderByID(
            @PathVariable Long paymentOrderId) throws Exception {


        PaymentOrder order = paymentService.getPaymentOrderById(paymentOrderId);
        return ResponseEntity.ok(order);

    }
    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> proceedPayment(
            @RequestParam String paymentId,
            @RequestParam String paymentLinkId

            ) throws Exception {
        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);
        Boolean order = paymentService.proceedPayment(paymentOrder, paymentId, paymentLinkId);
        return ResponseEntity.ok(order);

    }


}
