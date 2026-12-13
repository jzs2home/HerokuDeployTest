package com.tzu.beans;

public class HelloProxy implements IHello{
	private IHello hello;
	public HelloProxy(IHello hello) {
		this.hello=hello;
		
	}

	@Override
	public String helloWorld(String who) {
		return this.hello.helloWorld(who);
	}
}
