package cl.aacp9.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import cl.aacp9.service.OrderService;
import cl.aacp9.service.StoreService;

@Controller
public class FrontController {
	@Autowired
	private StoreService storeService;
	@Autowired
	private OrderService orderService;
	
	@GetMapping("/") //indica que es el primero en ejecutarse
	public ModelAndView home() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("stores", storeService.findAll());//"stores" es el objeto que envío a la  vista
		modelAndView.setViewName("home");//nombre de la página .html
		return modelAndView;
	}
	
	//mapping que ejecuta al pulsar el boton "Buscar" en la vista
	@RequestMapping(value = "showOrders", method = RequestMethod.POST)
	public ModelAndView showOrder(
			@RequestParam ("storeForm") String store, 
			@RequestParam ("stateForm") String state, 
			@RequestParam ("dateFromForm") String dateFrom, 
			@RequestParam ("dateUntilForm") String dateUntil) {

		ModelAndView modelAndView = new ModelAndView();

		if (!store.isEmpty() && !state.isEmpty() && !dateFrom.isEmpty() && !dateUntil.isEmpty()) {
			modelAndView.addObject("orders", orderService.reportListQueryParams(store, state, dateFrom, dateUntil));//"orders" es el objeto que envío a la  vista
		}		
		modelAndView.addObject("storeForm",store);
		modelAndView.addObject("stateForm",state);
		modelAndView.addObject("dateFromForm",dateFrom);
		modelAndView.addObject("dateUntilForm",dateUntil);
		
		modelAndView.addObject("stores", storeService.findAll());
		if (modelAndView.isEmpty()) {
			modelAndView.setViewName("/");
		} else {
			modelAndView.setViewName("home");
		}

		return modelAndView;
 
	}
	
}
