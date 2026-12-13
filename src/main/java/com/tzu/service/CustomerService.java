package com.tzu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.tzu.domain.Customers;
import com.tzu.domain.CustomersRepo;
import com.tzu.domain.CustomersRepository;
import com.tzu.domain.Message;
import com.tzu.domain.StatusMessage;
@RestController
public class CustomerService {
	//Data Field注入JdbcTemplate
	@Autowired
	private JdbcTemplate jdbcTemplate;
	//注入自訂Repository
	@Autowired
	private CustomersRepo customersRepo;
	//注入JpaRepository 實現DI(Dependency Injection)
	@Autowired
	private CustomersRepository customersReposit;
	//傳遞一份Json進來  進行相對客戶更新作業
	//方法參數 採用參數注入Parameter Injection
	@PutMapping(path="/api/customers/update/rawdata",
			consumes="application/json",produces="application/json")
	public Message customersUpdate(@RequestBody Customers customers) {
		Message message=new Message();
		//更新客戶資料
		String sql="update customers set companyname=?,address=?,phone=?,email=?,country=? where customerid=?";
		try {
		int affect=jdbcTemplate.update(sql,
				//Lambda PreparedStatementSetter interface 
				(st)->{
					//注入PreparedStatement物件，設定參數內容
					st.setString(1, customers.getCompanyname());
					st.setString(2, customers.getAddress());
					st.setString(3, customers.getPhone());
					st.setString(4, customers.getEmail());
					st.setString(5, customers.getCountry());
					st.setString(6, customers.getCustomerid());
				}
				);
		if(affect>0) {
			message.setCode(200);
			message.setMsg("客戶資料更新成功");
		}else {
			message.setCode(200);
			message.setMsg("查無該客戶資料更新");
		}
		}catch(DataAccessException ex) {
			message.setCode(400);
			message.setMsg("客戶資料更新失敗");
		}
		
		return message;
	}

	
	//刪除相對客戶資料
	//使用傳遞客戶編號資訊架構 採用QueryString http://xxx.xxx,xxx/xxx/xxx?cid=value&...
	@DeleteMapping(path="/api/customers/delete/byid",produces="application/json")
	public ResponseEntity<Object> customersDelete(@RequestParam(name="cid") String customerid) {
		System.out.println(customersRepo.getTemplate());
		var result=customersRepo.delete(customerid);
		ResponseEntity<Object> responseEntity=null;
		//判斷
		if (result>0) {
			//刪除成功
			Message msg=new Message();
			msg.setCode(200);
			msg.setMsg("客戶資料刪除成功");
			responseEntity=new ResponseEntity<>(msg,HttpStatus.OK);
			
		}else {
			//刪除不到資料 回應Http status code-400
			StatusMessage msg=new StatusMessage();
			msg.setCode(400);
			msg.setMsg("沒有這一個客戶");
			msg.setErrorCode("notfound");
			responseEntity=new ResponseEntity<>(msg,HttpStatus.BAD_REQUEST);
			
		}
		return responseEntity;
		
	}

	@GetMapping(path="/api/customers/all",produces="application/json")
	public List<Customers> jpaCustomersQuery() {
		//呼叫方法 找出所有客戶資料(物件）
		List<Customers> result=this.customersReposit.findAll();
		return result;
	}
	//傳遞客戶編號 進行相對客戶查詢
	@GetMapping(path="/api/customers/{cid}/rawdata",produces="application/json")
	public Customers jpaCustomersQryById(@PathVariable("cid")String customerid) {
		//借助進來的Jpa 透過自訂的方法進行單筆資料查詢
		return this.customersReposit.findByCustomerid(customerid);
		
	}
	
	//傳遞客國家別 進行相對客戶資料查詢
	@GetMapping(path="/api/customers/country/{country}/rawdata",produces="application/json")
	public List<Customers> jpaCustomersQryByCountry(@PathVariable("country")String country) {
			//借助進來的Jpa 透過自訂的方法進行單筆資料查詢
			return this.customersReposit.findByCountry(country);
			
	}
	//採用參數注入JavaBean
	//新增客戶資料
	@PostMapping(path="/api/customersadd",produces="application/json",consumes="application/json")
	public ResponseEntity<Message> customersInsert(@RequestBody Customers customer) {
		//判斷是否有存在這一筆客戶資料???
		Message msg=new Message();
		ResponseEntity<Message> response=null;
		var result=this.customersReposit.findByCustomerid(customer.getCustomerid());
		if(result==null) {
			//新增作業 採用JPA
			Customers oldCustomer=this.customersReposit.save(customer);
			msg.setCode(200);
			msg.setMsg("客戶新增成功");
			response=new ResponseEntity<>(msg,HttpStatus.OK);
		}else {
			msg.setCode(400);
			msg.setMsg("該客戶編號已經存在");
			response=new ResponseEntity<>(msg,HttpStatus.BAD_REQUEST);
		}
		
		return response;
	}
		
}
