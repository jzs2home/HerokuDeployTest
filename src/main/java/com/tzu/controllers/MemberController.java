package com.tzu.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.tzu.domain.Member;

//有關於會員操作的控制器Controller
@Controller
@RequestMapping(path="/member")
public class MemberController {
	//注入依賴物件DataSource
	@Autowired
	private DataSource datasource;
	
	
	//註冊Action(Method)
	@RequestMapping(path="/register",method= {RequestMethod.GET,RequestMethod.POST})
	public String register(@RequestParam(name="username")String userName
			,String password,String email
			,@RequestParam(name="realname")String realName) {
		//如何判斷傳送方式採用GET(直接調用表單頁面) or POST(進行會員註冊作業 資料???)
		System.out.println("register..."+userName);
		//直接調用表單頁面(註冊表單)
		return "memberregister";
	}
	//採用表單傳遞欄位進來之後 自動封裝到一個物件屬性去
	//註冊Action(Method)
	//參數按照型別 注入Injection該型別的物件
	//透過方法注入Servlet api-HttpServletRequest 
		@RequestMapping(path="/registerform",method= {RequestMethod.GET,RequestMethod.POST})
		public String registerForm(Model model,Member member) {
			//透過注入的依賴DataSource生產一個連接物件(連接上資料庫伺服器)
			String message=null;
			if(member.getUsername()!=null && member.getPassword()!=null) {
				Connection connection=null;
				try {
					connection=datasource.getConnection();
					System.out.println("資料庫:"+connection.getCatalog());
					//借助Jdbc進行會員註冊作業
					String sql="Insert Into members(username,password,roles) values(?,?,?)";
					//1.透過連接物件取出命令物件 配置新增SQL
					PreparedStatement st=connection.prepareStatement(sql);
					//2.設定參數
					st.setString(1,member.getUsername());
					st.setString(2, member.getPassword());
					st.setString(3, "USER");
					//3.完成新增作業
					int affect=st.executeUpdate();
					
					message="註冊成功!!!";
					//4.設定訊息
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					//設定狀態訊息
					message="會員名稱有問題!註冊失敗!!";
				}finally {
					//例外也好 正常也好 都要來這裡執行
					if(connection!=null) {
						//有開啟 進行關閉 將連接收集到Connection Pooling
						try {
							connection.close();
						} catch (SQLException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
				//要進行狀態持續 借助Model進行狀態持續 也就Thymeleaf template
				model.addAttribute("message", message);
				model.addAttribute("member", member);
				//如何判斷傳送方式採用GET(直接調用表單頁面) or POST(進行會員註冊作業 資料???)
				System.out.println("register..."+member.getUsername());
			}
			//直接調用表單頁面(註冊表單)
			//帶整個member到畫面渲染
			return "memberregister";
		}

}
