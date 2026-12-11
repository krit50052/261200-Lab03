//680610734 กฤตภาส บุญเรือง
public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    private boolean validateNameLength(String name){
        return (name.length() <= 30); // check name length, must be less than 30 char
    }

    private boolean validateBloodGroup(String bloodGroup){
        return bloodGroup.equalsIgnoreCase("A") || bloodGroup.equalsIgnoreCase("B") ||
                bloodGroup.equalsIgnoreCase("AB") || bloodGroup.equalsIgnoreCase("O");
    }

    private boolean validatePhoneNumber(String phoneNumber){
        return phoneNumber.matches("[0-9-]{7,15}"); // digits and dashes only, 7-15 chars
    }

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        if (validateNameLength(name))
            this.name = name;
        else this.name = "somchai";         //common Thai name
        if (birthYear <= 2026)              //this year is 2026, no future patient
            this.birthYear = birthYear;
        else this.birthYear= 2000;          //Assume that default birthyear is 2000
        if (30 <= height && height <=300)   //Thai height range 30-300 cm
            this.height = height;
        else this.height=160;               //Average Thai height
        if (0.5 <= weight && weight <= 500) //Thai weight range 0.5-500 kg
            this.weight = weight;
        else this.weight=60;                //Average Thai weight
        if (validateBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.toUpperCase();
        else this.bloodGroup = "O";         //most common blood group
        if (validatePhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber;
        else this.phoneNumber = "000-000-0000"; //default placeholder phone number
    }

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "O", "000-000-0000");
    }

    public Patient(){
        this(999,"unknown",2000,180,60);
        //if nothing is provided id=999, yob=2026, use defualt height and weight
    }

    public String getDetail(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;

    }

    public double getAge(int currentYear) {
        if (currentYear> 2000)  //assume that the system use after 2000
                return currentYear-birthYear;
        return -1;              //shows that there an error need further lookout
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBMI() {
        double heightInMeters = height / 100; // height is stored in cm
        return weight / (heightInMeters * heightInMeters);
    }
}
