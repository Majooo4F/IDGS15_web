package idgs15.venta_autos;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class VentaAutosApplication {

	public static void main(String[] args) {
		org.springframework.boot.SpringApplication.run(VentaAutosApplication.class, args);
	}

	@GetMapping("/")
	public String hello() {
		return "Hello, World!";
	}
}
