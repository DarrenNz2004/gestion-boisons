package org.example.app_gestion_boisons.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.app_gestion_boisons.entity.Boisson;
import org.example.app_gestion_boisons.entity.Vente;
import org.example.app_gestion_boisons.repository.BoissonRepository;
import org.example.app_gestion_boisons.repository.VenteRepository;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(name = "VenteServlet", urlPatterns = {"/ventes", "/vente/edit", "/vente/delete"})
public class VenteServlet extends HttpServlet {
    private final VenteRepository venteRepository = new VenteRepository();
    private final BoissonRepository boissonRepository = new BoissonRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getServletPath();

        switch (path) {
            case "/ventes":
                List<Vente> ventes = venteRepository.findAll();
                req.setAttribute("ventes", ventes);
                req.getRequestDispatcher("/WEB-INF/views/vente_list.jsp").forward(req, resp);
                break;

            case "/vente/edit":
                String idParam = req.getParameter("id");
                if (idParam != null && !idParam.isEmpty()) {
                    Vente vente = venteRepository.findById(Long.parseLong(idParam));
                    req.setAttribute("vente", vente);
                }
                List<Boisson> boissons = boissonRepository.findAll();
                req.setAttribute("boissons", boissons);
                req.getRequestDispatcher("/WEB-INF/views/vente_form.jsp").forward(req, resp);
                break;

            case "/vente/delete":
                String id = req.getParameter("id");
                if (id != null && !id.isEmpty()) {
                    venteRepository.delete(Long.parseLong(id));
                }
                resp.sendRedirect(req.getContextPath() + "/ventes");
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
            String boissonId = req.getParameter("boissonId");
            String quantiteParam = req.getParameter("quantite");

            Boisson boisson = boissonRepository.findById(Long.parseLong(boissonId));
            int quantite = Integer.parseInt(quantiteParam);

            Vente vente = (idParam != null && !idParam.isEmpty())
                    ? venteRepository.findById(Long.parseLong(idParam))
                    : new Vente();

            vente.setBoisson(boisson);
            vente.setQuantite(quantite);
            vente.setDateVente(LocalDateTime.now());

            venteRepository.save(vente);
            resp.sendRedirect(req.getContextPath() + "/ventes");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Erreur lors de l'enregistrement de la vente.");
            doGet(req, resp);
        }
    }
}
