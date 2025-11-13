package servlets;

import dao.PersonnelDAO;
import dao.PersonnelDAOImpl;
import model.Personnel;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ViewPersonnelServlet extends HttpServlet {
    private transient PersonnelDAO personnelDAO;

    @Override
    public void init() throws ServletException {
        personnelDAO = new PersonnelDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Personnel> personnelList = personnelDAO.getAllPersonnel();
        request.setAttribute("personnelList", personnelList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("view_personnel.jsp");
        dispatcher.forward(request, response);
    }
}
