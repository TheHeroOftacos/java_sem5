package lv.venta.controller;

import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lv.venta.model.Product;
import lv.venta.model.ProductType;

import org.springframework.ui.Model;

@Controller
@RequestMapping("/simple")
public class SimpleController {
	
	@GetMapping("/page")//localhost:9000/simple/page
	public String getShowPage() {
		System.out.println("Mans pirmais kontrolieris ir izsaukts");
		return "show-page";//tiks paradita show-page.html lapa ieks web parluka
	}
	
	@GetMapping("/data")//localhost:9000/simple/data
	public String getDataInPage(Model model) {
		System.out.println("izpildas datu kontrolieris");
		Random rand = new Random();
		String data = "@markuss " + rand.nextInt(2010, 2026);
		model.addAttribute("package",data);
		return "show-data-page";//tiks paradits show-data-page.html lapa
	}

	@GetMapping("/product")//localhost:9000/simple/product
	public String getProductInPage(Model model) {
		Product prod = new Product("Ābols", 0.99f, 5, "Grsigs", ProductType.FOOD);
		model.addAttribute("package", prod);
		return "show-one-product-page"; //tiks paradits show-one-product-page.html lapa
	}
}
