package com.ecommerce.automation.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.ecommerce.automation.utils.GmailOtpReader;

public class GmailOtpTest {
	@Test
	public void testGmailOtpReader() throws Exception {

	    String otp = GmailOtpReader.getLatestOtp(
	        "dharunk890@gmail.com"
	    );

	    System.out.println("OTP retrieved successfully: " + otp);

	    Assert.assertNotNull(otp);
	}

}
