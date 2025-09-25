package com.wakeup.wakeup.servicesImpl;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.wakeup.wakeup.entitites.User;
import com.wakeup.wakeup.services.UserService;

@Service
public class CallScheduler {

    private final CallService callService;
    private final UserService userService;

    public CallScheduler(CallService callService, UserService userService) {
        this.callService = callService;
        this.userService = userService;
    }

    @Scheduled(fixedRate = 60 * 1000) // Every 5 minute
    public synchronized void retryCalls() {
        List<User> users = userService.findAll();
        for (User user : users) {

            if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
                continue;
            }

            int retryCount = user.getRetryCount();
            int frequency = Integer.parseInt(user.getFrequency());

            if (retryCount < frequency) {
                callService.makeCall(user.getPhoneNumber(), user.getId());

                user.setRetryCount(retryCount + 1);
                userService.save(user);
            }

            if (user.getRetryCount() >= frequency) {
                System.out.println("User " + user.getPhoneNumber() + "completed retries. Marking it completed");
                user.setStatus("COMPLETED");
                userService.save(user);
            }

        }
    }
}
