package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import model.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Businesslayer.businesslayerimplementation.ToDoListBusinessImplementation;
import pojolayer.ToDoListPojo;
@WebServlet("/addlist")
public class ToDoListServlet extends HttpServlet {
	ToDoListBusinessImplementation toDoListBusinessImplementation=new ToDoListBusinessImplementation();
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String description=req.getParameter("description");
		String time =req.getParameter("time");
		String status=req.getParameter("status");

		ToDoListPojo toDoListPojo=new ToDoListPojo(description,time,status);

		String msg=toDoListBusinessImplementation.createList(toDoListPojo);
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
        String ui = null;
        try {
            ui = ViewInter.getUi();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        out.print(ui);
		
	
	}

}
