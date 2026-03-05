package com.klu.emailmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
@Component
public class EmailManager {
	@Autowired
	JavaMailSender jms;
	public void SendMail(String toemailid) {
		SimpleMailMessage smm=new SimpleMailMessage();
		smm.setTo(toemailid);
		smm.setSubject("Email Verification");
		smm.setText("It is Email Verification");
		jms.send(smm);
		
	}

}
