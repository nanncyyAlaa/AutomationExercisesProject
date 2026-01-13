package testPackage;
import java.io.FileNotFoundException;
import java.io.FileReader;

import com.google.gson.Gson;

    class CreateAccountUsers {

        public String gender;
        public String SignUpName;
        public String SignUpEmail;
        public String password;

        public String day;
        public String month;
        public String year;

        public String firstName;
        public String lastName;
        public String company;

        public String address1;
        public String address2;
        public String country;
        public String state;
        public String city;
        public String zipcode;
        public String mobileNumber;
    }
    class validLoginUsers {
        public String SignInPassword;
        public String SignInEmail;
    }
    class invalidLoginUsers {
    public String SignInEmail;
    public String SignInPassword;
    }
    class LogoutUser {
        public String SignInEmail;
        public String SignInPassword;
    }
    class InvalidRegisterUser {
        public String SignupEmail;
        public String SignupName;
    }
    class ContactUs{
        public String name;
        public String email;
        public String subject;
        public String message;
        public String filePath;
    }
    class Payment{
        public String LogInEmail;
        public String LogInPassword;
        public String gender;
        public String SignUpName;
        public String SignUpEmail;
        public String password;

        public String day;
        public String month;
        public String year;

        public String firstName;
        public String lastName;
        public String company;

        public String address1;
        public String address2;
        public String country;
        public String state;
        public String city;
        public String zipcode;
        public String mobileNumber;

        public String comment;
        public String namePayment;
        public String cardNumber;
        public String cvc;
        public String ExpiryM;
        public String ExpiryY;
    }

public class HelperClass {

    public static CreateAccountUsers[] ReadCreateAccountUsers(String fileName)
            throws FileNotFoundException {

        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);

        return gson.fromJson(reader, CreateAccountUsers[].class);
    }

    public static validLoginUsers[] ReadvalidLoginUsers(String fileName)
            throws FileNotFoundException {

        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);

        return gson.fromJson(reader, validLoginUsers[].class);
    }

    public static invalidLoginUsers[] ReadinvalidLoginUsers(String fileName)
            throws FileNotFoundException {
        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);
        return gson.fromJson(reader, invalidLoginUsers[].class);
    }
    public  static LogoutUser[] ReadLogoutUser(String fileName)
            throws FileNotFoundException {
        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);
        return gson.fromJson(reader, LogoutUser[].class);
    }
    public static InvalidRegisterUser[]  ReadinvalidLogoutUser(String fileName)
            throws FileNotFoundException {
        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);
        return gson.fromJson(reader, InvalidRegisterUser[].class);
    }
    public  static ContactUs[] ReadContactUs(String fileName)
            throws FileNotFoundException {
        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);
        return gson.fromJson(reader, ContactUs[].class);
    }
    public static Payment[] ReadPaymentData(String fileName) throws FileNotFoundException {
        Gson gson = new Gson();
        FileReader reader = new FileReader("src/test/resources/" + fileName);
        return gson.fromJson(reader,Payment[].class);
    }
}
