package com.wakeup.wakeup.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wakeup.wakeup.entitites.User;
import com.wakeup.wakeup.services.UserService;

@RestController
public class SpeechResultController {

    @Autowired
    private UserService userService;

    @PostMapping(value = "/handle-speech/{userId}", produces = MediaType.APPLICATION_XML_VALUE)
    public String handleSpeechResult(@PathVariable String userId,
            @RequestParam(value = "SpeechResult", required = false) String speechResult) {

        System.out.println("Speech Received for userId " + userId + ": " + speechResult);

        User user = userService.findById(userId);

        if (user == null) {
            System.out.println("No user fond for ID = " + userId);

            return "<Response><Say>Sorry, user not found.</Say></Response>";
        }

        String expectedKeyword = user.getKeyword().toLowerCase();

        if (speechResult != null && speechResult.toLowerCase().contains(expectedKeyword)) {
            userService.delete(user);
            System.out.println("User " + user.getName() + "Said the keyword! Deleted from retry list.");

            return "<Response><Say>Thank you! for confirmation, Have a nice day. Bye!</Say></Response>";
        } else {

            System.out.println("Keyword not matched. Continuing retries. ");
            return "<Response><Say> No Valid response detected. We Will try again later. </Say></Response>";
        }

    }
}
