package com.tzu.beans;

public class TWHello implements IHello{
	@Override
	public String helloWorld(String who) {
		return who+"吃飽了嗎?";
	}

}
