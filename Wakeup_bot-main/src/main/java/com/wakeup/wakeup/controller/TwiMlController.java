package com.wakeup.wakeup.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.wakeup.wakeup.entitites.User;
import com.wakeup.wakeup.services.UserService;

@RestController
public class TwiMlController {

    @Autowired
    private UserService userService;

    @RequestMapping(value = "/generate-twiml/{userId}", method = { RequestMethod.GET,
            RequestMethod.POST }, produces = MediaType.APPLICATION_XML_VALUE)
    public String generateTwiML(@PathVariable String userId) {
        User user = userService.findById(userId);

        if (user == null) {
            return "<Response><Say>Sorry, instruction not found.</Say></Response>";
        }

        System.out.println("user found: " + user.getName());

        // for speech recongition from target
        String gatherUrl = "https://d4d7-2401-4900-8823-5460-19af-ff29-da11-4e12.ngrok-free.app/handle-speech/"
                + userId;

        String keyword = user.getKeyword();
        // String twiml = "<Response><Say voice=\"alice\" language=\"en-IN\">"
        // + user.getMessage()
        // + "</Say></Response>";

        String twiml = "<Response>"
                + "<Gather input = \"speech\" timeout=\"5\" speechTimeout=\"auto\" action=\"" + gatherUrl
                + "\" method=\"POST\">"
                + "<Say voice= \"alice\" language=\"en-IN\">"
                + user.getMessage() + "Please say " + keyword + "to stop reminders."
                + "</Say>"
                + "</Gather>"
                + "<Say> We did not receive any response. We Will try again later. </Say>"
                + "</Response>";

        return twiml;
    }
}
