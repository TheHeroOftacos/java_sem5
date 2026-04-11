package lv.venta.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
		Product uden = new Product("udens", 9.99f, 500, "labs", ProductType.DRINK);
		model.addAttribute("package", uden);
		return "show-one-product-page"; //tiks paradits show-one-product-page.html lapa
	}
	@GetMapping("/products")//localhost:9000/simple/products
	public String getAllProductsInPage(Model model) {
		Product prod1 = new Product("Ābols", 0.99f, 5, "Grsigs", ProductType.FOOD);
		Product prod2 = new Product("udens", 9.99f, 500, "labs", ProductType.DRINK);
		Product prod3 = new Product("Apelsins", 0.50f, 100, "suligs", ProductType.FOOD);

		ArrayList<Product> allProducts = new ArrayList<Product>(Arrays.asList(prod1, prod2, prod3));
		model.addAttribute("package", allProducts);

		return "show-all-products-page"; //tiks paradits show-all-products-page.html lapa
	}
	@GetMapping("/add")//localhost:9000/simple/add
	public String addNewProduct(Model model){
		model.addAttribute("product", new Product());
		return "add-new-product-page";
	}

	@PostMapping("/add")
	public String postAddNewProduct(Product product) {
		System.out.println(product);
		return "redirect:/simple/page";
	}
}
