//680610734 กฤตภาส บุญเรือง
public class Main {
        public static void main(String[] args) {
            int currentYear = 2026;
            Patient unknown = new Patient();
            System.out.println(unknown.getDetail(currentYear));
            // Test valid patient
            Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
            System.out.println(validPt.getDetail(currentYear));

            // Test invalid patient
            Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
            System.out.println(invalidPt.getDetail(currentYear));

            // Test invalid currentYear
            currentYear = 1026;
            System.out.println(validPt.getDetail(currentYear));
            currentYear = 2026;

            // Test new constructor with blood group and phone number
            Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
            System.out.println(patient.getDetail(currentYear));
            System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        }
    }

