class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
class AgeValidator {
    static  void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or greater than 18");
        }
        System.out.println("Age is valid: " + age);
    }
}
public class agevalidity {
public static void main(String[] args) {
       try {
            int age = 15; // Example age to validate
            AgeValidator.validateAge(age);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }   
 }
