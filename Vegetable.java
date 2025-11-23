/**
 * Абстрактний базовий клас, що представляє овоч.
 * Реалізує Comparable для сортування за загальною калорійністю.
 */
public abstract class Vegetable implements Comparable<Vegetable> {

    private String name;
    private double caloriesPer100g;
    private double weightInGrams;

    /**
     * Конструктор для створення овоча.
     *
     * @param name            Назва овоча.
     * @param caloriesPer100g Калорійність на 100 грам.
     * @param weightInGrams   Вага овоча в салаті (у грамах).
     */
    public Vegetable(String name, double caloriesPer100g, double weightInGrams) {
        this.name = name;
        this.caloriesPer100g = caloriesPer100g;
        this.weightInGrams = weightInGrams;
    }

    /**
     * Розраховує загальну калорійність цього інгредієнта на основі його ваги.
     *
     * @return Загальна калорійність.
     */
    public double getTotalCalories() {
        return (caloriesPer100g / 100.0) * weightInGrams;
    }

    // --- Getters ---
    public String getName() {
        return name;
    }

    public double getCaloriesPer100g() {
        return caloriesPer100g;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    /**
     * Метод для сортування овочів за загальною калорійністю (за зростанням).
     */
    @Override
    public int compareTo(Vegetable other) {
        return Double.compare(this.getTotalCalories(), other.getTotalCalories());
    }

    @Override
    public String toString() {
        return String.format("%s (%.1f г) - %.2f ккал",
                name, weightInGrams, getTotalCalories());
    }
}