package com.tzu.beans;

public class HelloBean implements IHello {
	public String helloWorld(String who) {
		return who+"您好";
	}

}
