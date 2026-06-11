package Weather_Api.dto;

public class ErrorResponce {

	private String message;

	public ErrorResponce() {

	}

	public ErrorResponce(String message) {
		super();
		this.message = message;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
