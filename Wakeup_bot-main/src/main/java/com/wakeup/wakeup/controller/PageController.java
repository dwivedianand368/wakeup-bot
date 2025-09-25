package com.wakeup.wakeup.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.wakeup.wakeup.entitites.User;
import com.wakeup.wakeup.forms.UserForm;
import com.wakeup.wakeup.services.UserService;
import com.wakeup.wakeup.servicesImpl.CallService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @Autowired
    private CallService callService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    // @RequestMapping("/home")
    // public String homeview() {
    // return "home";
    // }

    @RequestMapping("/home")
    public String addrequest(Model model) {
        // view load hote hi ek fresh form jaye model attribute ka
        model.addAttribute("userForm", new UserForm());
        return "home";

    }

    // processing form

    @RequestMapping(value = "/home", method = RequestMethod.POST)
    public String home(@ModelAttribute UserForm userForm) {

        User user = userService.findByPhoneNumber(userForm.getPhoneNumber());

        if (user == null) {
            // create user if none exist
            user = new User();
            user.setPhoneNumber(userForm.getPhoneNumber());

        }
        // Update user properties (works for both new and existing users)
        user.setName(userForm.getName());
        user.setMessage(userForm.getMessage());
        user.setKeyword(userForm.getKeyword());
        user.setFrequency(userForm.getFrequency());
        user.setRetryCount(1);
        user.setStatus("ACTIVE");

        User savedUser = userService.save(user);
        System.out.println("Saved User ID: " + savedUser.getId());

        System.out.println(userForm);

        // Make initial call immediately

        callService.makeCall(savedUser.getPhoneNumber(), savedUser.getId());

        return "redirect:/home";

    }

}
