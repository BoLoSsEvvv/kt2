import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("А123БВ77", 2500.0, 5);
        Car compactCar = new Car("Е456КМ77", 1800.0, 4);
        Motorcycle motorcycle = new Motorcycle("В789АА77", 1200.0, 650.0);
        Truck truck = new Truck("Д321ОР77", 5000.0, 10.0);
        Truck smallTruck = new Truck("Б654СТ77", 3500.0, 3.5);

        System.out.println("Часть А. Стоимость аренды и страховка");
        System.out.println("Легковой автомобиль на 7 суток: " + car.calculateRentalCost(7) + " ₽");
        System.out.println("Легковой автомобиль на 10 суток: " + car.calculateRentalCost(10) + " ₽");
        System.out.println("Мотоцикл на 10 суток: " + motorcycle.calculateRentalCost(10) + " ₽");
        System.out.println("Грузовик на 10 суток: " + truck.calculateRentalCost(10) + " ₽");
        System.out.println("Страховка легкового автомобиля: " + car.getInsuranceFee() + " ₽");
        System.out.println("Страховка грузовика: " + truck.getInsuranceFee() + " ₽");

        System.out.println("\nЧасть Б. Автопарк");
        List<Vehicle> fleet = new ArrayList<>();
        fleet.add(car);
        fleet.add(compactCar);
        fleet.add(motorcycle);
        fleet.add(truck);
        fleet.add(smallTruck);
        printFleet(fleet);

        System.out.println("\nЧасть В. Уникальность номеров и поиск");
        Set<String> uniquePlates = new HashSet<>();
        for (Vehicle vehicle : fleet) {
            uniquePlates.add(vehicle.getPlateNumber());
        }
        boolean hasDuplicates = uniquePlates.size() != fleet.size();
        System.out.println("Есть дубликаты номеров: " + (hasDuplicates ? "да" : "нет"));

        Map<String, Vehicle> byPlate = new HashMap<>();
        for (Vehicle vehicle : fleet) {
            byPlate.put(vehicle.getPlateNumber(), vehicle);
        }
        String searchPlate = "А123БВ77";
        System.out.println("Поиск по номеру " + searchPlate + ": " + byPlate.get(searchPlate));

        System.out.println("\nЧасть Г. Равенство автомобилей и очередь на обслуживание");
        HashSet<Vehicle> samePlateVehicles = new HashSet<>();
        samePlateVehicles.add(new Car("А123БВ77", 2500.0, 5));
        samePlateVehicles.add(new Car("А123БВ77", 4000.0, 7));
        System.out.println("Размер множества с одинаковыми номерами: " + samePlateVehicles.size());
        System.out.println("set.size() == 1: " + (samePlateVehicles.size() == 1));

        Queue<Vehicle> serviceQueue = new LinkedList<>();
        serviceQueue.offer(truck);
        serviceQueue.offer(car);
        serviceQueue.offer(motorcycle);
        System.out.println("Обслуживание в порядке поступления:");
        while (!serviceQueue.isEmpty()) {
            System.out.println(serviceQueue.poll());
        }

        System.out.println("\nЧасть Д. Сортировка по дневной ставке");
        Collections.sort(fleet);
        printFleet(fleet);

        System.out.println("\nСортировка по госномеру");
        Collections.sort(fleet, new ByPlateComparator());
        printFleet(fleet);

        System.out.println("\nЧасть Е. Самый дешёвый вариант");
        Vehicle cheapest = findCheapest(fleet, Comparator.comparingDouble(Vehicle::getDailyRate));
        System.out.println(cheapest);
    }

    private static void printFleet(List<Vehicle> fleet) {
        for (Vehicle vehicle : fleet) {
            System.out.println(vehicle);
        }
    }

    public static <T> T findCheapest(List<T> list, Comparator<T> comparator) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Список не должен быть пустым");
        }

        T cheapest = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            T candidate = list.get(i);
            if (comparator.compare(candidate, cheapest) < 0) {
                cheapest = candidate;
            }
        }
        return cheapest;
    }
}
