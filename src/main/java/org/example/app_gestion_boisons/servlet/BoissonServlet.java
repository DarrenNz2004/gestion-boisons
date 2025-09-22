package org.example.app_gestion_boisons.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.app_gestion_boisons.entity.Boisson;
import org.example.app_gestion_boisons.entity.Categorie;
import org.example.app_gestion_boisons.repository.BoissonRepository;
import org.example.app_gestion_boisons.repository.CategorieRepository;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "BoissonServlet", urlPatterns = {"/boissons", "/boisson/edit", "/boisson/delete"})
public class BoissonServlet extends HttpServlet {
    private final BoissonRepository boissonRepository = new BoissonRepository();
    private final CategorieRepository categorieRepository = new CategorieRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getServletPath();

        switch (path) {
            case "/boissons":
                List<Boisson> boissons = boissonRepository.findAll();
                req.setAttribute("boissons", boissons);
                req.getRequestDispatcher("/WEB-INF/views/boisson_list.jsp").forward(req, resp);
                break;

            case "/boisson/edit":
                String id = req.getParameter("id");
                if (id != null && !id.isEmpty()) {
                    Boisson boisson = boissonRepository.findById(Long.parseLong(id));
                    req.setAttribute("boisson", boisson);
                }
                List<Categorie> categories = categorieRepository.findAll();
                req.setAttribute("categories", categories);
                req.getRequestDispatcher("/WEB-INF/views/boisson_form.jsp").forward(req, resp);
                break;

            case "/boisson/delete":
                String deleteId = req.getParameter("id");
                if (deleteId != null) {
                    boissonRepository.delete(Long.parseLong(deleteId));
                }
                resp.sendRedirect(req.getContextPath() + "/boissons");
                break;

            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            String idParam = req.getParameter("id");
            String nom = req.getParameter("nom");
            double prix = Double.parseDouble(req.getParameter("prix"));
            long categorieId = Long.parseLong(req.getParameter("categorieId"));

            Boisson boisson = (idParam != null && !idParam.isEmpty())
                    ? boissonRepository.findById(Long.parseLong(idParam))
                    : new Boisson();

            boisson.setNom(nom);
            boisson.setPrix(prix);
            boisson.setCategorie(categorieRepository.findById(categorieId));

            boissonRepository.save(boisson);
            resp.sendRedirect(req.getContextPath() + "/boissons");

        } catch (Exception e) {
            // log exception
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors de l'enregistrement de la boisson.");
            doGet(req, resp);
        }
    }
}
