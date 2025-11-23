/**
 * Клас, що представляє Томат.
 */
public class Tomato extends Vegetable {

    /**
     * Конструктор для Томата.
     *
     * @param weightInGrams Вага томата в грамах.
     */
    public Tomato(double weightInGrams) {
        // Калорійність (приблизно 18 ккал/100г)
        super("Томат", 18.0, weightInGrams);
    }
}