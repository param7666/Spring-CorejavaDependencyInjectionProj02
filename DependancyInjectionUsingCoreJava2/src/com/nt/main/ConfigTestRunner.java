package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.Config;
import com.nt.sbeans.WishMessageGenerator;

public class ConfigTestRunner {
public static void main(String[] args) {
	AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Config.class);
	WishMessageGenerator wmg=ctx.getBean(WishMessageGenerator.class);
	wmg.generate();
}
}
