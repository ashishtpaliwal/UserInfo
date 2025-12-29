package User.UserInfo.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

@Entity
@Table(name="UserTable")
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	  @Column(nullable = false)
	    private String firstName;

	    private String lastName;

	    @Column(nullable = false, unique = true)
	    private String email;

	    @Column(nullable = false, unique = true, length = 10)
	    private Long mobileNumber;

	    private String addressLine;
	    private String city;
	    private String state;
	    private String country;
	    private String pinCode;
		
	    public Long getId() {
			return Id;
		}
		public void setId(Long id) {
			Id = id;
		}
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public Long getMobileNumber() {
			return mobileNumber;
		}
		public void setMobileNumber(Long mobileNumber) {
			this.mobileNumber = mobileNumber;
		}
		public String getAddressLine() {
			return addressLine;
		}
		public void setAddressLine(String addressLine) {
			this.addressLine = addressLine;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		public String getState() {
			return state;
		}
		public void setState(String state) {
			this.state = state;
		}
		public String getCountry() {
			return country;
		}
		public void setCountry(String country) {
			this.country = country;
		}
		public String getPinCode() {
			return pinCode;
		}
		public void setPinCode(String pinCode) {
			this.pinCode = pinCode;
		}
		@Override
		public String toString() {
			return "User [Id=" + Id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
					+ ", mobileNumber=" + mobileNumber + ", addressLine=" + addressLine + ", city=" + city + ", state="
					+ state + ", country=" + country + ", pinCode=" + pinCode + "]";
		}
		public User() {
			
		}
		public User(Long id, String firstName, String lastName, String email, Long mobileNumber, String addressLine,
				String city, String state, String country, String pinCode) {
			
			this.Id =id;
			this.firstName = firstName;
			this.lastName = lastName;
			this.email = email;
			this.mobileNumber = mobileNumber;
			this.addressLine = addressLine;
			this.city = city;
			this.state = state;
			this.country = country;
			this.pinCode = pinCode;
		}
	    
	    
		
		
	    
	    
}
