package Lecture_from_11_21;

/**
 * Интерфейс описывает отправку списка победителей
 */
public interface ISendWinners {
    /** обязательный для реализации метод **/
    void send(Animal[] winners);
}
