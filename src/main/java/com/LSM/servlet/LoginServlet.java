package com.LSM.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//System.out.println("로그인 호출");
		String mid =request.getParameter("mid");
		//System.out.println("login.jsp에서 넘겨받은 " +  mid);
		String mpw =request.getParameter("mpw");
		//System.out.println("login.jsp에서 넘겨받은 " +  mpw);

		if(mid.equals("tiger") && mpw.equals("12345")) {
			//session에 id값을 저장하면 로그인 성공
			HttpSession session = request.getSession(); //session생성하는 방법, session은 jsp내장객체 이므로 java에서 그냥사용안됨, 따로 선언해줘야함 (HttpSession)
			session.setAttribute("sid", mid);//세션에 id값 저장하기
			response.sendRedirect("welcome.jsp");
		} else {
			//request.setAttribute("failId", mid); //이쪽은 실패한 id값이 옴
			//request.getRequestDispatcher("loginFail.jsp").forward(request, response); //getRequestDispatcher->()페이지로 이동하는데 forward객체를 실어서 같이보냄
			request.setAttribute("errorMsg", "아이디또는 비밀번호가 잘못되었습니다. 다시 확인해주세요");
			request.getRequestDispatcher("login.jsp").forward(request, response);
			
		}
		
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response); //doPost의 request,response를 doGet에 실어서 보내기에 method를 get이나 post나 동일하게 실행될수 있게됨, get에게 위임
	}

}
