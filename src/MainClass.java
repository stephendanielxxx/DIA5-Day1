import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/*
This class is for main app
 */
public class MainClass {
    /*
        this method is for main function
        java -jar main.jar Destria daniel stephen
     */
    public static void main(String[] args) {
        System.out.println("Hello World");

        String userName = "Stephen";
        final int age = 17;
        boolean isStudent = true; // true or false
        System.out.println("Username : " + userName + " | Age : " + age + " | student status : " + isStudent);


        ArrayList<String> carBrand = new ArrayList<>();
        carBrand.add("Honda");
        carBrand.add("BYD");
        carBrand.add("Suzuki");
        carBrand.add("Toyota");

        System.out.println(carBrand);
//        carBrand.remove(0); // ctrl + /
//        System.out.println(carBrand);

        /*
        array
         */
        String[] cars = {"Toyota", "Mitsubishi", "Suzuki"};
        System.out.println(cars[0]);

        /*
            hash mapExample
         */
        HashMap<String, String> mapExample = new HashMap<>();
        mapExample.put("name", "hilmy");
        String name = mapExample.get("name");
        System.out.println("hash mapExample name : " + name);
        mapExample.put("age", "20");
        mapExample.put("name", "daniel");
        String name2 = mapExample.get("name");
        System.out.println("hash mapExample name : " + name2);
        System.out.println(mapExample);

        /*
            this is loop section
         */
        int startIndex = 0;
        while (startIndex < 5) {
            System.out.println("index = " + startIndex);
            startIndex++;
        }
        for (int x = 0; x < 5; x++) {
            System.out.println("x = " + x);
        }
        for (String brand : carBrand) {
            System.out.println("brand : " + brand);
        }
        carBrand.forEach(car -> {
            System.out.println("car : " + car);
        });

        /*
            this is conditional section
         */
        if (carBrand.size() > 5) {
            System.out.println("Size > 5");
        } else if (carBrand.size() > 2) {
            System.out.println("Size > 2");
        } else {
            System.out.println("False");
        }

        //switch case
        String username = args[0];
        switch (username) {
            case "Stephen":
                System.out.println("stephen");
                break;
            case "daniel":
                System.out.println("daniel");
                break;
            case "destria":
                System.out.println("destria");
                break;
            case "daffa":
                System.out.println("daffa");
                break;
            default:
                System.out.println("default name");
                break;
        }

        //java stream
        List<String> filteredCar = carBrand.stream().filter(car ->
                car.contains("a")).toList();
        System.out.println(filteredCar);

        Optional<String> firstCar = carBrand.stream().filter(car ->
                car.contains("z")).findFirst();
        firstCar.ifPresentOrElse(
                car -> {
                    System.out.println(car);
                },
                () -> {
                    System.out.println("Empty");
                }
        );
        //alternative optional validation
//        if (firstCar.isPresent()) {
//            System.out.println(firstCar.get());
//        } else {
//            System.out.println("Empty");
//        }

        /*
            java stream map
         */
        List<String> mappedList = carBrand.stream()
                .map(car -> car.replaceAll("a", "*"))
                .map(car -> car.replaceAll("u", "*")).toList();
        System.out.println(mappedList);

        /*
            try catch
         */
//        try{
//            carBrand.get(5);
////            throw new CustomException("error");
//        }catch (Exception e){
//            e.printStackTrace();
//            System.out.println("Program error");
//        }

        Car myCar = new Car();
        myCar.setPrice(1000);

        System.out.println("Car price : " + myCar.getPrice());

        Honda honda = new Honda();
        honda.setPlate("B123BU");
        System.out.println("Honda number : " + honda.getPlate());
    }
}
