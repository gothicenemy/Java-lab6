/**
 * Клас, що представляє Огірок.
 */
public class Cucumber extends Vegetable {

    /**
     * Конструктор для Огірка.
     *
     * @param weightInGrams Вага огірка в грамах.
     */
    public Cucumber(double weightInGrams) {
        // Калорійність (приблизно 15 ккал/100г)
        super("Огірок", 15.0, weightInGrams);
    }
}