package com.tzu.config;

import org.springframework.web.filter.DelegatingFilterProxy;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import jakarta.servlet.Filter;

public class ApplicationInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected String[] getServletMappings() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Filter[] getServletFilters() {
		//建構Delegating Filter代理
		DelegatingFilterProxy proxy=new DelegatingFilterProxy();
		proxy.setTargetBeanName("apikeyFilter");
		// TODO Auto-generated method stub
		return new Filter[] {proxy};
	}
	

}
