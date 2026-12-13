package com.tzu.filter;
import java.io.IOException;




import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.tzu.domain.ApiKeyEntity;
import com.tzu.domain.ApiKeyRepository;

import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



//@Component()
//@WebFilter(filterName="apikey",urlPatterns= {"/api/*"})
public class ApiKeyFilter implements Filter{
	//Data Field
	private Logger logger=LoggerFactory.getLogger(ApiKeyFilter.class);
	private ApiKeyRepository reposit;
	
	public ApiKeyRepository getReposit() {
		return reposit;
	}



	public void setReposit(ApiKeyRepository reposit) {
		this.reposit = reposit;
	}



	//聆聽Filter物件之後引發事件 初始化
	public void init(FilterConfig filterConfig) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("Filter物件活過來了");
	}

	

	@Override
	public void doFilter(jakarta.servlet.ServletRequest req, 
			jakarta.servlet.ServletResponse resp,
			jakarta.servlet.FilterChain chain) throws IOException, jakarta.servlet.ServletException {
		//將兩個參數轉型到Http
				HttpServletRequest request=(HttpServletRequest)req;
				HttpServletResponse response=(HttpServletResponse)resp;
				//採用logger進行稽核訊息
				logger.info("Filter 服務啟動了");
				//透過request取出Headers
				String apikey=request.getHeader("CK");
				//判斷是否帶key
				if(apikey==null) {
					//不允許過去
					response.sendError(401,"沒有apikey...");
				}else {
					//TODO 進行合理key驗證 存取資料庫key table
					ApiKeyEntity entity=this.reposit.findByKey(apikey);
					if(entity!=null) {
					//...
					//往下走
						chain.doFilter(request, response);
					}else
					{
						//不允許過去
						response.sendError(401,"沒有apikey...");
					}
				}
				//Response也會經過這裡
				//沒有往下走 沒有doFilterChain() 
				//卡在這裡 沒有回應
		
	}

	
	

}
