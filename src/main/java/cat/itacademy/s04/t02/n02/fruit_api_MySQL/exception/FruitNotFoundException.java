package cat.itacademy.s04.t02.n02.fruit_api_MySQL.exception;

public class FruitNotFoundException extends RuntimeException {
    public FruitNotFoundException(Long id) {
        super("Fruit with id: " + id + ", not found");
    }
}
