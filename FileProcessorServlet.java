package com.project.servlets;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.project.utils.ParallelFileProcessor;

@WebServlet("/FileProcessorServlet")
public class FileProcessorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ---- 1. Get folder path ----
        String folderPath = request.getParameter("folderPath");
        String operation = request.getParameter("operation");
        String pattern = request.getParameter("pattern");

        String result;

        try {
            switch (operation) {
                case "wordcount":
                    result = ParallelFileProcessor.runParallelWordCount(folderPath, 4);
                    break;

                case "pattern":
                    if (pattern == null || pattern.trim().isEmpty()) {
                        result = "Please enter a pattern to search for.";
                    } else {
                        result = ParallelFileProcessor.runParallelPatternSearch(folderPath, pattern, 4);
                    }
                    break;

                case "transform":
                    result = ParallelFileProcessor.runParallelTransformation(folderPath, 4);
                    break;

                default:
                    result = "Invalid operation selected!";
            }
        } catch (Exception e) {
            e.printStackTrace();
            result = "Error: " + e.getMessage();
        }

        // ---- 2. Forward result to JSP ----
        request.setAttribute("result", result);
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}
