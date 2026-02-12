import com.library.Book;
import com.library.Reader;
import com.objects.Person;
import com.objects.Phone;

public class Main {
    public static void main(String[] args) {
        System.out.println("-------------1-------------");
        Phone iphone = new Phone(230, "87006005040", "iPhone 10");
        System.out.println("Номер: " + iphone.getNumber() + ", модель: " + iphone.getModel() + ", вес: " + iphone.getWeight());
        iphone.receiveCall("Евгений");

        Phone pixel = new Phone("89008007060", "Google Pixel");
        System.out.println("Номер: " + pixel.getNumber() + ", модель: " + pixel.getModel() + ", вес: " + pixel.getWeight());
        pixel.receiveCall("Арсений");

        Phone xiaomi = new Phone();
        System.out.println("Номер: " + xiaomi.getNumber() + ", модель: " + xiaomi.getModel() + ", вес: " + xiaomi.getWeight());
        xiaomi.receiveCall("Виталий");
        xiaomi.sendMessage("85006007080");
        xiaomi.receiveCall("Игнат", "85003002010");

        System.out.println("-------------2-------------");
        Person ivanov = new Person("Иванов И.И.", 25);
        ivanov.move();
        ivanov.talk();

        Person personX = new Person();
        personX.talk();
        personX.move();

        System.out.println("-------------3-------------");
        Reader[] readers = new Reader[2];
        readers[0] = new Reader("Иванов И.И.", "ЭУ", "01.03.2000", "89008007060", 1234);
        readers[1] = new Reader("Петров А.А.", "ИВТ", "23.09.2003", "86005007090", 4321);

        String[] titles = {"Приключения", "Словарь", "Сказки"};

        Book[] books = new Book[3];
        books[0] = new Book("Приключения", "Сидоров А.А");
        books[1] = new Book("Словарь", "Сидоров А.А");
        books[2] = new Book("Учебник", "Сидоров А.А");

        readers[0].takeBook(books);
        readers[0].takeBook(2);
        readers[1].takeBook(titles);

        readers[0].returnBook(books);
        readers[0].returnBook(2);
        readers[1].returnBook(titles);
    }
}
