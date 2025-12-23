
public class User {

    private String name;
    private int age;
    User(String name, int age) {
        this.name = name;
        if(age >= 0 && age <= 120) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Ошибка: Возраст должен быть от 0 до 120. Получено: " + age);
        }
    }
    String getName() {
        return name;
    }
    int getAge() {
        return age;
    }

    void setName(String newName) {
        if(newName != null && !newName.trim().isEmpty()) {
            this.name = newName;
        } else {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
    }
    void info() {
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
    }
}
