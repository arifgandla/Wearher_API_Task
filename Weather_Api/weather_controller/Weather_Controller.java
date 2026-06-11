package Weather_Api.weather_controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Weather_Api.dto.ForeCastResponce;
import Weather_Api.weather_Service.weather_Service;

@RestController
@RequestMapping("/api/weather")
public class Weather_Controller {

	@Autowired
	weather_Service service;

	@GetMapping("/forecast")
	public ForeCastResponce getresponce(@RequestParam String city) {
		if (city == null || city.trim().isEmpty()) {
			throw new RuntimeException("City name is required");
		}
		return service.getWeather(city);
	}
}
