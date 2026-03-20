package com.uth.pickleball.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Controller
public class VnpayController {
    @PostMapping("/vnpay/redirect")
    public void redirectToVnpay(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String amount = request.getParameter("amount");
        String orderId = request.getParameter("order_id");
        String orderDesc = request.getParameter("order_desc");
        String orderType = request.getParameter("order_type");
        String language = request.getParameter("language");

        String phpUrl = "http://localhost/vnpay_php/vnpay_create_payment.php";

        StringBuilder html = new StringBuilder();
        html.append("<html><body onload='document.forms[0].submit()'>");
        html.append("<form method='post' action='" + phpUrl + "'>");
        html.append("<input type='hidden' name='amount' value='" + amount + "'/>");
        html.append("<input type='hidden' name='order_id' value='" + orderId + "'/>");
        html.append("<input type='hidden' name='order_desc' value='" + orderDesc + "'/>");
        html.append("<input type='hidden' name='order_type' value='" + orderType + "'/>");
        html.append("<input type='hidden' name='language' value='" + language + "'/>");
        html.append("<input type='hidden' name='bank_code' value=''/>");
        html.append("<input type='hidden' name='txtexpire' value=''/>");
        html.append("<input type='hidden' name='txt_billing_mobile' value=''/>");
        html.append("<input type='hidden' name='txt_billing_email' value=''/>");
        html.append("<input type='hidden' name='txt_billing_fullname' value=''/>");
        html.append("<input type='hidden' name='txt_inv_addr1' value=''/>");
        html.append("<input type='hidden' name='txt_bill_city' value=''/>");
        html.append("<input type='hidden' name='txt_bill_country' value=''/>");
        html.append("<input type='hidden' name='txt_bill_state' value=''/>");
        html.append("<input type='hidden' name='txt_inv_mobile' value=''/>");
        html.append("<input type='hidden' name='txt_inv_email' value=''/>");
        html.append("<input type='hidden' name='txt_inv_customer' value=''/>");
        html.append("<input type='hidden' name='txt_inv_addr1' value=''/>");
        html.append("<input type='hidden' name='txt_inv_company' value=''/>");
        html.append("<input type='hidden' name='txt_inv_taxcode' value=''/>");
        html.append("<input type='hidden' name='cbo_inv_type' value=''/>");
        html.append("<input type='hidden' name='redirect' value='1'/>");
        html.append("</form></body></html>");
        response.setContentType("text/html");
        response.getWriter().write(html.toString());
    }
}