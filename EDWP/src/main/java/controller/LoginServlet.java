package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import model.UserAccount;
import dao.LoginDao;



@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private LoginDao loginDao;

    public void init() {
        loginDao = new LoginDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        UserAccount useraccount = new UserAccount();
        useraccount.setEmail(email);
        useraccount.setPassword(password);
        
        
        
        try {
            if (loginDao.validate(useraccount)) {
                
            	RequestDispatcher dispatcher=
              		  request.getRequestDispatcher("loginsuccess.html");
                dispatcher.forward(request, response);
            } else {
            	RequestDispatcher dispatcher=
                		  request.getRequestDispatcher("loginfailure.html");
                  dispatcher.forward(request, response);
	}
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

	
}