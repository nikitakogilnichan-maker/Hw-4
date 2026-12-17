
public class Task1 {
    public static void main(String[]args){
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Прямой порядок:");
            for (int i = 0; i < numbers.length; i++){
                System.out.println(numbers[i] + "");
            }
        System.out.println();

        System.out.println("Обратный порядок: ");
        for (int i = numbers.length - 1; i >= 0; i--){
            System.out.println(numbers[i] + " ");
        }
    }
}
