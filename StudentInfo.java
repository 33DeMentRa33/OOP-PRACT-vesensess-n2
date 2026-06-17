public class StudentInfo {
    public static void main(String[] args) {

        String name = "Анна Смирнова";          
        int age = 19;
        double averageGrade = 4.7;
        boolean isStudent = true;
        char gender = 'Ж';

        System.out.println("Информация о студенте");
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age + " лет");
        System.out.println("Средний балл по географии: " + averageGrade);
        System.out.println("Является студентом: " + (isStudent ? "Да" : "Нет"));
        System.out.println("Пол: " + gender);
    }
}