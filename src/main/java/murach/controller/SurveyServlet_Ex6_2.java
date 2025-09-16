package murach.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import murach.model.User_Ex6_2;

public class SurveyServlet_Ex6_2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	
    	request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
        String url = "/index.html";
		
		// get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }

        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/index.html";    // the "join" page
        } else if (action.equals("add")) {
        	// get parameters from the request
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String heardFrom = request.getParameter("heardFrom");
            String wantsUpdates = request.getParameter("wantsUpdates");
            String contactVia = request.getParameter("contactVia");
            
            // process paramters
            if (heardFrom == null) {
                heardFrom = "NA";
            }
            if (wantsUpdates == null) {
                wantsUpdates = "No";
            }
            else {
                wantsUpdates = "Yes";
            }
            
            // store data in User object
            User_Ex6_2 user = new User_Ex6_2();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);        
            user.setHeardFrom(heardFrom);        
            user.setWantsUpdates(wantsUpdates);
            user.setContactVia(contactVia);

            // store User object in request
            request.setAttribute("user", user);
            
            // forward request to JSP
            url = "/survey.jsp";
        }
    
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}