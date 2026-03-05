package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.emailmanager.EmailManager;

@RestController
@RequestMapping("/emailsend")
public class EmailController {
	@Autowired
	EmailManager em;
	@PostMapping("/email")
	public String sendemail(@RequestParam String toemailid) {
		em.SendMail(toemailid);
		return "Mail was sent successfully";
	}
	
	

}
