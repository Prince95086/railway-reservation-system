package reservation;

public class Passenger {
    private String name;
    private int age;
    private String gender;
    private String contactNumber;

    public Passenger(String name, int age, String gender, String contactNumber) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    @Override
    public String toString() {
        return "Passenger{name='" + name + "', age=" + age + 
               ", gender='" + gender + "', contactNumber='" + contactNumber + "'}";
    }
}