import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Клас, що представляє Салат.
 * Містить список інгредієнтів (овочів) та виконує операції над ними.
 */
public class Salad {

    private List<Vegetable> ingredients;

    public Salad() {
        this.ingredients = new ArrayList<>();
    }

    /**
     * Додає овоч до салату.
     */
    public void addIngredient(Vegetable vegetable) {
        if (vegetable != null) {
            this.ingredients.add(vegetable);
        }
    }

    /**
     * Розраховує загальну калорійність салату.
     *
     * @return Загальна калорійність салату.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (Vegetable veg : ingredients) {
            totalCalories += veg.getTotalCalories();
        }
        return totalCalories;
    }

    /**
     * Сортує овочі в салаті за загальною калорійністю.
     */
    public void sortVegetablesByCalories() {
        Collections.sort(ingredients);
    }

    /**
     * Знаходить овочі в салаті, загальна калорійність яких
     * потрапляє у заданий діапазон.
     *
     * @param minCalories Мінімальна калорійність (включно).
     * @param maxCalories Максимальна калорійність (включно).
     * @return Список овочів, що відповідають діапазону.
     * @throws IllegalArgumentException якщо діапазон некоректний.
     */
    public List<Vegetable> findVegetablesByCalorieRange(double minCalories, double maxCalories) {
        // Обробка виключної ситуації
        if (minCalories < 0 || maxCalories < 0 || minCalories > maxCalories) {
            throw new IllegalArgumentException("Некоректний діапазон калорійності.");
        }

        List<Vegetable> foundVegetables = new ArrayList<>();
        for (Vegetable veg : ingredients) {
            double cal = veg.getTotalCalories();
            if (cal >= minCalories && cal <= maxCalories) {
                foundVegetables.add(veg);
            }
        }
        return foundVegetables;
    }

    /**
     * Повертає поточний список інгредієнтів.
     */
    public List<Vegetable> getIngredients() {
        return ingredients;
    }
}