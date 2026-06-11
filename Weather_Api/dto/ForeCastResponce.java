package Weather_Api.dto;

import java.util.List;

public class ForeCastResponce {
	private String city;
	private String country;
	private List<ForeCastItem> forecast;

	public ForeCastResponce() {

	}

	public ForeCastResponce(String city, String country, List<ForeCastItem> forecast) {
		super();
		this.city = city;
		this.country = country;
		this.forecast = forecast;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public List<ForeCastItem> getForecast() {
		return forecast;
	}

	public void setForecast(List<ForeCastItem> forecast) {
		this.forecast = forecast;
	}

}
