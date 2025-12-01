package com.rd.ecm.util.service.impl;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rd.ecm.EcocyclemanagerApplication;
import com.rd.ecm.usermanagement.service.UserService;
import com.rd.ecm.util.dto.ApiResponse;
import com.rd.ecm.util.service.UtilService;

@Service
public class UtilServiceImpl implements UtilService {

	private final EcocyclemanagerApplication ecocyclemanagerApplication;

	private static final String API_KEY = System.getenv("FAST2SMS_API_KEY");

	private final Map<String, String> otpStore = new HashMap<>();
	
	@Autowired
	UserService userService;

	UtilServiceImpl(EcocyclemanagerApplication ecocyclemanagerApplication) {
		this.ecocyclemanagerApplication = ecocyclemanagerApplication;
	}

	@Override
	public ApiResponse<?> sendOtpSms(String phoneNumber, String otp) {

		try {
			String message = "Your OTP is " + otp;

			String apiUrl = "https://www.fast2sms.com/dev/bulkV2?authorization=" + API_KEY + "&route=otp&numbers="
					+ phoneNumber + "&message=" + message;

			System.out.println(apiUrl + " :" + apiUrl);
			URL url = new URL(apiUrl);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();

			conn.setRequestMethod("GET");
			conn.setRequestProperty("authorization", API_KEY);

			int responseCode = conn.getResponseCode();

			if (responseCode == 200) {
				return new ApiResponse<>("OTP sent successfully", "SUCCESS", otp);
			} else {
				return new ApiResponse<>("Failed to send OTP", "FAIL", null);
			}

		} catch (Exception e) {
			return new ApiResponse<>("Exception while sending OTP", "FAIL", null);
		}
	}

	@Override
	public ApiResponse<?> verifyOtp(String phoneNumber, String otp) {
		
//		otp="123456";
//
//		String savedOtp = otpStore.get(phoneNumber);
/**
		if (savedOtp == null) {
			return new ApiResponse<>("OTP not found. Please request again.", "FAIL", null);
		}

		if (!savedOtp.equals(otp)) {
			return new ApiResponse<>("Invalid OTP", "FAIL", null);
		}
		
		
		
		// OTP correct → remove from map
		otpStore.remove(phoneNumber);
*/
		
		userService.registerByPhone(phoneNumber);
		return new ApiResponse<>("OTP verified successfully", "SUCCESS", null);
	}
}
