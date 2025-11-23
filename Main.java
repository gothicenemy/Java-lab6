import java.util.ArrayList;
import java.util.List;

/**
 * Головний клас для демонстрації роботи власної колекції.
 */
public class Main {

    public static void main(String[] args) {

        // Тестування конструкторів
        MyVegetableList list1 = new MyVegetableList();
        list1.add(new Tomato(100));
        System.out.println("List1 (Empty constr): " + list1.size());

        MyVegetableList list2 = new MyVegetableList(new Cucumber(200));
        System.out.println("List2 (Single element): " + list2.get(0));

        List<Vegetable> standardList = new ArrayList<>();
        standardList.add(new Carrot(50));
        standardList.add(new Tomato(150));
        MyVegetableList list3 = new MyVegetableList(standardList);
        System.out.println("List3 (Collection constr): " + list3.size());

        // Тестування зростання масиву (+30%)
        MyVegetableList bigList = new MyVegetableList();
        for (int i = 0; i < 20; i++) {
            bigList.add(new Tomato(100 + i));
        }
        System.out.println("Size after 20 additions: " + bigList.size());
        System.out.println("Element at 19: " + bigList.get(19));

        // Тестування методів
        bigList.add(0, new Carrot(300));
        System.out.println("After add at 0: " + bigList.get(0));

        bigList.remove(0);
        System.out.println("After remove at 0: " + bigList.get(0));

        Vegetable v = new Cucumber(555);
        bigList.add(v);
        System.out.println("Contains created cucumber: " + bigList.contains(v));

        // Перебір через ітератор
        System.out.println("--- Iterator check ---");
        int counter = 0;
        for (Vegetable veg : bigList) {
            System.out.println(veg);
            counter++;
            if (counter >= 3) break;
        }
    }
}