package com.razorpay.controller;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Controller
public class RazorpayController
{
	@Value("${razorpay.key.id}")
	private String key;
	@Value("${razorpay.key.secret}")
	private String secret;
	
	@PostMapping("/create_order")
	@ResponseBody
	public String createOrder(@RequestParam int amount) throws RazorpayException
	{
	
		RazorpayClient client = new RazorpayClient(key, secret);
		
		JSONObject orderRequest = new JSONObject();
		orderRequest.put("amount", amount*1000); 
		orderRequest.put("currency", "INR");
		orderRequest.put("reciept", "txn_1234");
		
		Order order = client.orders.create(orderRequest);
		
		return order.toString();
	}
}
