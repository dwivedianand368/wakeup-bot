package com.wakeup.wakeup.servicesImpl;

import java.net.URI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Call;
import com.twilio.type.PhoneNumber;

@Service
public class CallService {

    @Value("${twilio.account_sid}")
    private String accountSid;

    @Value("${twilio.auth_token}")
    private String authToken;

    @Value("${twilio.phone_number}")
    private String twilioPhoneNumber;

    public void makeCall(String toPhoneNumber, String userId) {

        try {
            Twilio.init(accountSid, authToken);

            URI messageUri = URI.create(
                    "https://d4d7-2401-4900-8823-5460-19af-ff29-da11-4e12.ngrok-free.app/generate-twiml/" + userId);

            Call call = Call.creator(new PhoneNumber(toPhoneNumber), new PhoneNumber(twilioPhoneNumber), messageUri)
                    .create();

            System.out.println("Call Initiated, SID: " + call.getSid());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
