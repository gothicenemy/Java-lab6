/**
 * Клас, що представляє Моркву.
 */
public class Carrot extends Vegetable {

    /**
     * Конструктор для Моркви.
     *
     * @param weightInGrams Вага моркви в грамах.
     */
    public Carrot(double weightInGrams) {
        // Калорійність (приблизно 41 ккал/100г)
        super("Морква", 41.0, weightInGrams);
    }
}