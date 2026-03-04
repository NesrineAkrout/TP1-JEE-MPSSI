package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ServletVerification")
public class ServletVerification extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public ServletVerification() {
        super();
       
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html;charset=UTF-8");

	        // Récupération des données
	        String nom = request.getParameter("nom");
	        String prenom = request.getParameter("prenom");
	        String login = request.getParameter("login");
	        String password = request.getParameter("password");

	        PrintWriter out = response.getWriter();

	        // Génération HTML dynamique
	        out.println("<html><body>");
	        out.println("<h2>Résultat Identification</h2>");

	        out.println("<p>Nom : " + nom + "</p>");
	        out.println("<p>Prénom : " + prenom + "</p>");
	        out.println("<p>Login : " + login + "</p>");

	        // Vérification simple
	        if("admin".equals(login) && "1234".equals(password)) {
	            out.println("<h3 style='color:green'>Connexion réussie</h3>");
	        } else {
	            out.println("<h3 style='color:red'>Login ou mot de passe incorrect</h3>");
	        }

	        out.println("</body></html>");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 response.setContentType("text/html;charset=UTF-8");

	        // Récupération des données
	        String nom = request.getParameter("nom");
	        String prenom = request.getParameter("prenom");
	        String login = request.getParameter("login");
	        String password = request.getParameter("password");

	        PrintWriter out = response.getWriter();

	        // Génération HTML dynamique
	        out.println("<html><body>");
	        out.println("<h2>Résultat Identification</h2>");

	        out.println("<p>Nom : " + nom + "</p>");
	        out.println("<p>Prénom : " + prenom + "</p>");
	        out.println("<p>Login : " + login + "</p>");

	        // Vérification simple
	        if("admin".equals(login) && "1234".equals(password)) {
	            out.println("<h3 style='color:green'>Connexion réussie</h3>");
	        } else {
	            out.println("<h3 style='color:red'>Login ou mot de passe incorrect</h3>");
	        }

	        out.println("</body></html>");
	}

}
