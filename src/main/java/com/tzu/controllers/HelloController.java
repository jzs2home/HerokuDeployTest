package com.tzu.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.tzu.beans.HelloBean;
import com.tzu.beans.HelloProxy;

@Controller
@RequestMapping(path="/hello")
public class HelloController {
	//Attribute(Data Field) 借助Data Field進行依賴關係的物件注入(使用型別認定)
	@Autowired
	private HelloBean helloBean;
	//注入Proxy
	@Autowired
	private HelloProxy proxy;

	//打招呼的功能(借助注入依賴的物件Spring Bean(從Spring Cintainer))
	//採用參數架構QueryString架構 http://hosted/xxx/xxx?w=value
	@RequestMapping(path="/helloworld",method=RequestMethod.GET)
	public String helloWorld(@RequestParam(name="w") String who,Model model) {
		//處理結果,如何調用到View Page去 進行Server side渲染
		String content=this.helloBean.helloWorld(who);
		//借助方法注入進來的Model進行狀態持續(隱含Request生命週期狀態)
		model.addAttribute("message", content);
		
		System.out.println(content);
		return "hello"; //hello.html
	}
	
	@RequestMapping(path="/helloworldproxy",method=RequestMethod.GET)
	public String helloWorldIoC(@RequestParam(name="w") String who,Model model) {
		//處理結果,如何調用到View Page去 進行Server side渲染
		String content=this.proxy.helloWorld(who);
		//借助方法注入進來的Model進行狀態持續(隱含Request生命週期狀態)
		model.addAttribute("message", content);
		
		System.out.println(content);
		return "hello"; //hello.html
	}
}
