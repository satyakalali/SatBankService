package com.newbank.servlet;

import com.newbank.model.UserAccount;
import com.newbank.service.BankService;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class BalanceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");

        if (username == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        BankService bankService = BankService.getInstance();
        UserAccount account = bankService.getAccount(username);

        if (account != null) {
            request.setAttribute("balance", account.getBalance());
            request.getRequestDispatcher("balance.jsp").forward(request, response);
        } else {
            response.sendRedirect("index.jsp");
        }
    }
}
