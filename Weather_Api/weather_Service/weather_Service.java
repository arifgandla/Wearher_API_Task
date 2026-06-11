package Weather_Api.weather_Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import Weather_Api.dto.ForeCastItem;
import Weather_Api.dto.ForeCastResponce;

@Service
public class weather_Service {

	private static final String API_KEY = "13ca0c89d8cd04873921fbc32a542965";
	private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric";

	public ForeCastResponce getWeather(String city) {

		try {

			RestTemplate restTemplate = new RestTemplate();

			String url = String.format(BASE_URL, city, API_KEY);

			Map<String, Object> response = restTemplate.getForObject(url, Map.class);

			String cityName = (String) response.get("name");

			Map<String, Object> sys = (Map<String, Object>) response.get("sys");

			String country = (String) sys.get("country");

			Map<String, Object> main = (Map<String, Object>) response.get("main");

			double temperature = Double.parseDouble(main.get("temp").toString());

			Integer humidity = Integer.parseInt(main.get("humidity").toString());

			List<Map<String, Object>> weather = (List<Map<String, Object>>) response.get("weather");

			String description = weather.get(0).get("description").toString();

			ForeCastItem item = new ForeCastItem(LocalDate.now().toString(), temperature, humidity, description);

			return new ForeCastResponce(cityName, country, List.of(item));

		} catch (HttpClientErrorException.NotFound ex) {

			throw new RuntimeException("Invalid city name: " + city);

		} catch (HttpClientErrorException.Unauthorized ex) {

			throw new RuntimeException("Invalid API Key");

		} catch (ResourceAccessException ex) {

			throw new RuntimeException("Weather service unavailable");

		} catch (Exception ex) {

			throw new RuntimeException("Unexpected error occurred");
		}
	}
}
