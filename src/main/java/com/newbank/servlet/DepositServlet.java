package com.newbank.servlet;

import com.newbank.service.BankService;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DepositServlet extends HttpServlet {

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
                throw new NumberFormatException();
            }

            BankService bankService = BankService.getInstance();
            bankService.deposit(username, amount);

            request.setAttribute("message", "Deposit successful! Amount: $" + amount);
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid amount");
            request.getRequestDispatcher("deposit.jsp").forward(request, response);
        }
    }
}
