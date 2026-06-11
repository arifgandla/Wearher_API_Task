package Weather_Api.dto;

public class ForeCastItem {
	private String date;
	private double temperature;
	private Integer humidity;
	private String description;

	public ForeCastItem() {

	}

	public ForeCastItem(String date, double temperature, Integer humidity, String description) {
		super();
		this.date = date;
		this.temperature = temperature;
		this.humidity = humidity;
		this.description = description;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}

	public Integer getHumidity() {
		return humidity;
	}

	public void setHumidity(Integer humidity) {
		this.humidity = humidity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
