package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;

@WebServlet(name = "ChefDetailsServlet", urlPatterns = "/chefDetails")
public class ChefDetailsServlet extends HttpServlet {

    private final SpringTemplateEngine springTemplateEngine;
    private final ChefService chefService;
    private final DishService dishService;

    public ChefDetailsServlet(SpringTemplateEngine springTemplateEngine, ChefService chefService, DishService dishService) {
        this.springTemplateEngine = springTemplateEngine;
        this.chefService = chefService;
        this.dishService = dishService;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String chefIdStr = req.getParameter("chefId");
        String dishIdStr = req.getParameter("dishId");

        if (chefIdStr == null || dishIdStr == null || chefIdStr.isEmpty() || dishIdStr.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing chefId or dishId");
            return;
        }

        try {
            Long chefId = Long.valueOf(chefIdStr);
            Long dishId = Long.valueOf(dishIdStr);

            Chef chef = chefService.findById(chefId);
            Dish dish = dishService.findById(dishId);

            if (chef == null || dish == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Chef or Dish not found");
                return;
            }

            dishService.update(dish.getId(), dish.getDishId(), dish.getName(), dish.getCuisine(), dish.getPreparationTime(), chefId);

            IWebExchange webExchange = JakartaServletWebApplication
                    .buildApplication(getServletContext())
                    .buildExchange(req, resp);

            WebContext context = new WebContext(webExchange);
            context.setVariable("chef", chef);
            context.setVariable("dishes", dishService.listDishesByChef(chefId));

            springTemplateEngine.process("chefDetails.html", context, resp.getWriter());

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid ID format");
        }
    }
}
