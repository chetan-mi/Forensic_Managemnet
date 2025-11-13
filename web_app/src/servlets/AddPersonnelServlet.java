package servlets;

import dao.PersonnelDAO;
import dao.PersonnelDAOImpl;
import model.Personnel;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddPersonnelServlet extends HttpServlet {
    private transient PersonnelDAO personnelDAO;

    @Override
    public void init() throws ServletException {
        personnelDAO = new PersonnelDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Personnel personnel = new Personnel();
        personnel.setName(request.getParameter("name"));
        personnel.setRole(request.getParameter("role"));
        personnel.setContactInfo(request.getParameter("contact_info"));

        personnelDAO.addPersonnel(personnel);
        response.sendRedirect("view_personnel.jsp");
    }
}
