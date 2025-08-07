package com.LSM.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/**
 * Servlet implementation class DoTest
 */
@WebServlet("/DoTest")
public class DoTest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DoTest() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doProcess(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doProcess(request, response);
	}
	private void doProcess(HttpServletRequest request, HttpServletResponse response) throws UnsupportedEncodingException {
		request.setCharacterEncoding("utf-8");
		
		String uri = request.getRequestURI(); //클라이언트가 요청한 uri
		// uri를 출력->http://localhost:8888/jsp_webServlet/login.do
		String con = request.getContextPath();
		// con->http://localhost:8888/jsp_webServlet/
		String command = uri.substring(con.length());
		//command -> login.do\
		String viewPage = "";
		if(command.equals("/login.do")) {
			
		}else if (command.equals("/loginOk.do")) {
			String mid =request.getParameter("mid");
			//System.out.println("login.jsp에서 넘겨받은 " +  mid);
			String mpw =request.getParameter("mpw");
			//System.out.println("login.jsp에서 넘겨받은 " +  mpw);
			
		}else if (command.equals("/welcome.do")) {
}
	}
}
