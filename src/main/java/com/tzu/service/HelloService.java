package com.tzu.service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//設計一個RESTful Service
@RestController
public class HelloService {
	
	//提供一個回應字串訊息 查詢作業(GET)
	//produces 決定Http Response Header Content-Type 
	@GetMapping(path="/api/hello/helloworld/rawdata",produces= "text/plain")
	public String helloWorld() {
		return "<font size='7' color='red'>您好</font>";
	}
	//互動資訊採用QueryString
		@GetMapping(path="/api/hello/helloworld/raw",produces="text/plain")
		public String helloWorldParam(String who) {
			return who+" 您好";
		}
		//互動資訊採用QueryString
		@GetMapping(path="/api/hello/helloworld/raw2",produces="text/plain")
			public String helloWorldParam2(@RequestParam(name="w")String who) {
				return who+" Hello World";
			}
		//互動資訊採用QueryString
		@GetMapping(path="/api/hello/helloworld/who/{who}/raw",produces="text/plain")
				public String helloWorldParam3(@PathVariable(name="who")String who) {
					return who+" 吃飽沒";
				}
		
}

