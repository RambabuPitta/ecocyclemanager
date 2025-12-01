package com.rd.ecm.util.service;

import com.rd.ecm.util.dto.ApiResponse;

public interface UtilService {

    ApiResponse<?> sendOtpSms(String phoneNumber, String otp);

	ApiResponse<?> verifyOtp(String phoneNumber, String otp);

}
