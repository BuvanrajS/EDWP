package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import dao.UserAccountDao;
import model.UserAccount;

@WebServlet("/UserAccountServlet")
public class UserAccountServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserAccountDao useraccountDao = new UserAccountDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         
        // Forward to user registration page
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("useraccountregister.html");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String secretcode = request.getParameter("secretcode");

        boolean hasError = false;

        if (email == null || password == null || secretcode == null|| email.trim().isEmpty() || password.trim().isEmpty() || secretcode.trim().isEmpty()) {
            hasError = true;
        }

        if (hasError) {RequestDispatcher dispatcher = 
        		this.getServletContext().getRequestDispatcher("useraccountnotregistered.html");

	    dispatcher.forward(request, response);
	    
        } else {
            UserAccount useraccount = new UserAccount();
            useraccount.setEmail(email);
            useraccount.setPassword(password);
            useraccount.setSecretcode(secretcode);

            try {
                useraccountDao.registerUserAccount(useraccount);
            } catch (Exception e) {
                e.printStackTrace();
            }
            RequestDispatcher dispatcher=
            		  request.getRequestDispatcher("registerdetails.html");
              dispatcher.forward(request, response);
        
        }
    }
}
