package com.rd.ecm.util.controller;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rd.ecm.util.dto.ApiResponse;
import com.rd.ecm.util.dto.OtpRequest;
import com.rd.ecm.util.service.UtilService;

@RestController
@RequestMapping("/public")
public class PublicEndpoints {
	@Autowired
	private UtilService utilService;

	@PostMapping("/send-otp")
	public ApiResponse<?> sendOtp(@RequestBody OtpRequest request) {

		String otp = String.valueOf(new Random().nextInt(900000) + 100000);
		
		System.out.println(otp);

		return utilService.sendOtpSms(request.getPhoneNumber(), otp);
	}
	@PostMapping("/verify-otp")
	public ApiResponse<?> verifyOtp(@RequestBody OtpRequest request) {
	    return utilService.verifyOtp(request.getPhoneNumber(), request.getOtp());
	}

}
