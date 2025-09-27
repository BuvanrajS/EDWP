package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.UserAccount;
import dao.ForgotDao;

@WebServlet("/ForgotServlet")
public class ForgotServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ForgotDao forgotDao;

	public void init() {
		forgotDao = new ForgotDao();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher("forget.html");
		dispatcher.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String secretcode = request.getParameter("secretcode");

		UserAccount useraccount = new UserAccount();
		useraccount.setEmail(email);
		useraccount.setSecretcode(secretcode);
		try {
			String pswd = forgotDao.validate(useraccount);
			if (pswd != null) {
				PrintWriter out = response.getWriter();

				out.println("<html><body>");
				out.println("<tr><th>Your Password is</th></tr>");
				out.println("<tr><td>" + pswd + "</td></tr>");
				out.println("<html><body>");
			} else {
				RequestDispatcher dispatcher = request.getRequestDispatcher("passworderror.html");
				dispatcher.forward(request, response);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
