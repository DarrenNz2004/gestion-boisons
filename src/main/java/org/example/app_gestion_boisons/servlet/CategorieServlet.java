package org.example.app_gestion_boisons.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.app_gestion_boisons.entity.Categorie;
import org.example.app_gestion_boisons.repository.CategorieRepository;

import java.io.IOException;

@WebServlet(name = "CategorieServlet", urlPatterns = {"/categories", "/categorie/edit", "/categorie/delete"})
public class CategorieServlet extends HttpServlet {
    private final CategorieRepository categorieRepository = new CategorieRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getServletPath();

        switch (action) {
            case "/categories":
                request.setAttribute("categories", categorieRepository.findAll());
                request.getRequestDispatcher("/WEB-INF/views/categorie_list.jsp").forward(request, response);
                break;

            case "/categorie/edit":
                String idParam = request.getParameter("id");
                Categorie categorie = (idParam != null && !idParam.isEmpty())
                        ? categorieRepository.findById(Long.parseLong(idParam))
                        : new Categorie();
                request.setAttribute("categorie", categorie);
                request.getRequestDispatcher("/WEB-INF/views/categorie_form.jsp").forward(request, response);
                break;

            case "/categorie/delete":
                Long id = Long.parseLong(request.getParameter("id"));
                Categorie toDelete = categorieRepository.findById(id);
                if (toDelete != null) {
                    categorieRepository.delete(toDelete);
                }
                response.sendRedirect(request.getContextPath() + "/categories");
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        Categorie categorie;

        if (idParam != null && !idParam.isEmpty()) {
            categorie = categorieRepository.findById(Long.parseLong(idParam));
        } else {
            categorie = new Categorie();
        }

        categorie.setNom(request.getParameter("nom"));
        categorieRepository.save(categorie);

        response.sendRedirect(request.getContextPath() + "/categories");
    }
}
