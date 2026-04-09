package randomGenerator;

import basePage.BasePage;

import java.util.Random;

public class RandomGenerator extends BasePage {
    Random random = new Random();

    public String getName() {
        String[] names = {"Arun", "Vijay", "Karthik", "Surya", "Rahul"};
        return names[random.nextInt(names.length)];
    }


    public String getLastName() {
        String[] names = {"Kumar", "Raj", "Sharma", "Reddy", "Singh"};
        return names[random.nextInt(names.length)];
    }


    public String getEmail() {
        return "user" + System.currentTimeMillis() + "@yopmail.com";
    }


    public String getPassword() {
        return "Test@" + getRandomNumber(4);
    }


    public String getAddress() {
        String[] address = {
                "12, Gandhi Street",
                "45, Anna Nagar",
                "78, MG Road",
                "23, T Nagar"
        };
        return address[random.nextInt(address.length)];
    }


    public String getCity() {
        String[] cities = {"Chennai", "Bangalore", "Hyderabad", "Mumbai"};
        return cities[random.nextInt(cities.length)];
    }


    public String getState() {
        String[] states = {"Tamil Nadu", "Karnataka", "Telangana", "Maharashtra"};
        return states[random.nextInt(states.length)];
    }


    public String getZipCode() {
        return getRandomNumber(6);
    }


    public String getMobileNumber() {
        return "9" + getRandomNumber(9);
    }


    public String getRandomNumber(int length) {
        String numbers = "0123456789";
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append(numbers.charAt(random.nextInt(numbers.length())));
        }
        return sb.toString();
    }
}
