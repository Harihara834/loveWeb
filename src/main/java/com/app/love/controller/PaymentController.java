package com.app.love.controller;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.love.entity.LoveSession;
import com.app.love.entity.Proposal;
import com.app.love.repository.LoveSessionRepository;
import com.app.love.repository.ProposalRepository;
import com.app.love.service.LoveSessionService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
import com.app.love.service.ProposalPaymentService;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentController {

    // private final String KEY = "rzp_test_xxxxx";
    // private final String SECRET = "xxxxxxxx";


    @Value("${razorpay.key}")
    private String KEY;

    @Value("${razorpay.secret}")
    private String SECRET;

    @Autowired
    private LoveSessionRepository repo;

    @Autowired
    private LoveSessionService service;

    @Autowired
    private ProposalRepository proposalRepository;

    @Autowired
    private ProposalPaymentService proposalPaymentService;

    // 🪜 STEP 1 — Create Razorpay Order
    @PostMapping("/create-order/{sessionId}")
    public String createOrder(@PathVariable Long sessionId) throws Exception {

        LoveSession session = repo.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        RazorpayClient client = new RazorpayClient(KEY, SECRET);

        JSONObject options = new JSONObject();
        options.put("amount", 9900); // ₹99
        options.put("currency", "INR");
        options.put("receipt", "love_" + sessionId);

        Order order = client.orders.create(options);

        session.setRazorpayOrderId(order.get("id"));
        repo.save(session);

        return order.toString();
    }

    // 🪜 STEP 2 — Verify Payment & Generate Link
    @PostMapping("/verify")
    public Map<String, String> verifyPayment(@RequestBody Map<String, String> data) throws Exception {

        Long sessionId = Long.parseLong(data.get("sessionId"));
        String orderId = data.get("razorpay_order_id");
        String paymentId = data.get("razorpay_payment_id");
        String signature = data.get("razorpay_signature");

        String payload = orderId + "|" + paymentId;

        boolean valid = Utils.verifySignature(payload, signature, SECRET);

        if (!valid)
            throw new RuntimeException("Payment verification failed");

        String link = service.unlockSession(sessionId, paymentId);

        return Map.of("shareLink", link);
    }

    @PostMapping("/proposal/create-order/{proposalId}")
public String createProposalOrder(@PathVariable String proposalId) throws Exception {

    Proposal proposal = proposalRepository.findById(proposalId)
            .orElseThrow(() -> new RuntimeException("Proposal not found"));

    RazorpayClient client = new RazorpayClient(KEY, SECRET);

    JSONObject options = new JSONObject();
    options.put("amount", 9900);
    options.put("currency", "INR");
    // FIX: short unique receipt (must be < 40 chars)
    String receipt = "prop_" + System.currentTimeMillis();
    options.put("receipt", receipt);

    Order order = client.orders.create(options);

    proposal.setRazorpayOrderId(order.get("id"));
    proposalRepository.save(proposal);

    return order.toString();
}

@PostMapping("/proposal/verify")
public Map<String, String> verifyProposalPayment(@RequestBody Map<String, String> data) throws Exception {

    String proposalId = data.get("proposalId");
    String orderId = data.get("razorpay_order_id");
    String paymentId = data.get("razorpay_payment_id");
    String signature = data.get("razorpay_signature");

    String payload = orderId + "|" + paymentId;

    // boolean valid = Utils.verifySignature(payload, signature, SECRET);

    // if (!valid)
    //     throw new RuntimeException("Payment verification failed");

    boolean valid = true;

    String link = proposalPaymentService.unlockAfterPayment(proposalId, paymentId);

    return Map.of("shareLink", link);
}

@PostMapping("/proposal/free-unlock/{proposalId}")
public Map<String, String> unlockFree(@PathVariable String proposalId) {

    String link = proposalPaymentService.unlockWithoutPayment(proposalId);

    return Map.of("shareLink", link);
}


}
