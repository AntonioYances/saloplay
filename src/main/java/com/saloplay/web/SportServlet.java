package org.example.web;


import org.example.dao.SportDao;
import org.example.model.Sport;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/sports")
public class SportServlet {

    private final SportDao sportDao = new SportDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if (action == null || action.equals("list")) {
                List<Sport> sports = sportDao.findAll();
                request.setAttribute("sports", sports);
                request.getRequestDispatcher("/WEB-INF/views/sports-list.jsp").forward(request, response);
                return;
            }

            if (action.equals("new")) {
                request.getRequestDispatcher("/WEB-INF/views/sport-form.jsp").forward(request, response);
                return;
            }

            if (action.equals("edit")) {
                int id = Integer.parseInt(request.getParameter("id"));
                Sport sport = sportDao.findById(id);
                request.setAttribute("sport", sport);
                request.getRequestDispatcher("/WEB-INF/views/sport-form.jsp").forward(request, response);
                return;
            }

            response.sendRedirect(request.getContextPath() + "/sports");
        } catch (SQLException e) {
            request.setAttribute("error", "Error BD: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/sports-list.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("create".equals(action)) {
                String name = request.getParameter("name");
                validateName(name);
                sportDao.insert(new Sport(name));
                response.sendRedirect(request.getContextPath() + "/sports");
                return;
            }

            if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                validateName(name);
                sportDao.update(new Sport(id, name));
                response.sendRedirect(request.getContextPath() + "/sports");
                return;
            }

            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                sportDao.delete(id);
                response.sendRedirect(request.getContextPath() + "/sports");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/sports");
        } catch (SQLException e) {
            request.setAttribute("error", "Error BD: " + e.getMessage());
            doGet(request, response);
        } catch (IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del deporte no puede estar vacío.");
        }
        if (name.length() > 50) {
            throw new IllegalArgumentException("El nombre del deporte no puede superar 50 caracteres.");
        }
    }
}
