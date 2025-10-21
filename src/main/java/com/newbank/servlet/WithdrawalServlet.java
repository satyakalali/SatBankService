package com.newbank.servlet;

import com.newbank.service.BankService;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class WithdrawalServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");

        if (username == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        try {
            double amount = Double.parseDouble(request.getParameter("amount"));

            if (amount <= 0) {
                request.setAttribute("errorMessage", "Amount must be positive");
                request.getRequestDispatcher("withdraw.jsp").forward(request, response);
                return;
            }

            BankService bankService = BankService.getInstance();
            boolean success = bankService.withdraw(username, amount);

            if (success) {
                request.setAttribute("message", "Withdrawal successful! Amount: $" + amount);
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Insufficient balance");
                request.getRequestDispatcher("withdraw.jsp").forward(request, response);
            }

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid amount");
            request.getRequestDispatcher("withdraw.jsp").forward(request, response);
        }
    }
}
