import java.util.ArrayList;
import java.util.Scanner;

public class NumberStats {
    public static void main(String[] args) {
        // Run "java NumberStats.java test" to check your methods
        if (args.length > 0 && args[0].equals("test")) {
            runChecks();
            return;
        }

        Scanner myScanner = new Scanner(System.in);

        String input = "";
        ArrayList<Integer> mylist = new ArrayList<Integer>(); 

        while(!input.equals("done")){
            System.out.println("please enter a number or \"done\"");
            input = myScanner.nextLine();
            //if you enter done the first time
            if(input.equals("done")){
                break;
            }else{
                try{
                    mylist.add(Integer.parseInt(input));
                }catch(NumberFormatException e){
                    
                }
            }
        }

        if(!mylist.isEmpty()){
            //convert to array
            int[] myints = new int[mylist.size()];

            for(int i = 0; i < mylist.size(); i++){
                myints[i] = mylist.get(i);
            }

            System.out.println("Count: " + mylist.size());
            System.out.println("Sum: " + sum(myints));
            System.out.println("Average: " + average(myints));
            System.out.println("Min: " + min(myints));
            System.out.println("Max: " + max(myints));
            System.out.println("Evens: " + countEvens(myints));
        }else{
            System.out.println("No numbers entered");
        }
        // TODO step 3: ask for numbers until the user types "done"
        // TODO step 4: store them somewhere that can grow
        // TODO step 5: handle the case where no numbers were entered
        // TODO: print Count, Sum, Average, Min, Max, Evens

        myScanner.close();
    }

    // TODO step 1: add up all numbers
    public static int sum(int[] numbers) {
        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            sum += numbers[i];
        }
        return sum;
    }

    // TODO step 1: smallest number (works with negatives too!)
    public static int min(int[] numbers) {
        int min = numbers[0];
        for(int i = 1; i < numbers.length; i++){
            if(numbers[i] < min){
                min = numbers[i];
            }
        } 
        return min;
    }

    // TODO step 1: largest number (works with negatives too!)
    public static int max(int[] numbers) {
        int max = numbers[0];
        for(int i = 1; i < numbers.length; i++){
            if(numbers[i] > max){
                max = numbers[i];
            }
        }
        return max;
    }

    // TODO step 1: how many numbers are even? (negative numbers can be even too)
    public static int countEvens(int[] numbers) {
        int count = 0;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] % 2 == 0){
                count ++;
            }
        }
        return count;
    }

    // TODO step 2: average as a decimal number
    public static double average(int[] numbers) {
        return (double) sum(numbers) / numbers.length;
    }

    //Extra, give back sotred array (lets say ascending)
    public static int[] sorted(int[] numbers){
        for(int i = 0; i < numbers.length; i++){
            for(int j = i + 1; j < numbers.length -1; j++){
                if(numbers[j] < numbers[i]){
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
        return numbers;
    }

    // ---------------------------------------------------------------
    // Checks: you don't need to change anything below this line
    // ---------------------------------------------------------------
    private static int passed = 0;
    private static int total = 0;

    private static void runChecks() {
        check("sum {1,2,3}", sum(new int[]{1, 2, 3}), 6);
        check("sum {-5,5}", sum(new int[]{-5, 5}), 0);
        check("min {4,-2,10}", min(new int[]{4, -2, 10}), -2);
        check("min {-3,-7,-1}", min(new int[]{-3, -7, -1}), -7);
        check("max {4,-2,10}", max(new int[]{4, -2, 10}), 10);
        check("max {-3,-7,-1}", max(new int[]{-3, -7, -1}), -1);
        check("countEvens {1,2,3,4}", countEvens(new int[]{1, 2, 3, 4}), 2);
        check("countEvens {-2,-3,0}", countEvens(new int[]{-2, -3, 0}), 2);
        check("average {1,2}", average(new int[]{1, 2}), 1.5);
        check("average {4,-2,10}", average(new int[]{4, -2, 10}), 4.0);
        checkarray("sorted {5,3,-3,0,10}", sorted(new int[]{5,3,-3,0,10}), new int[]{-3,0,3,5,10});
        System.out.println("\n" + passed + " / " + total + " checks passed");
    }

    private static void check(String name, double actual, double expected) {
        total++;
        if (Math.abs(actual - expected) < 0.0001) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            System.out.println("FAIL  " + name + "  expected " + expected + " but got " + actual);
        }
    }

    private static void checkarray(String name, int[] actual, int[] expected) {
        total++;
        boolean flag = true;

        for(int i = 0; i < actual.length; i++){
            if(Math.abs(actual[i] - expected[i]) < 0.0001){
                System.out.println("PASS " + name);
            }else{
                System.out.println("FAIL " + name + " expected " + expected[i] + " but got " + actual[i]);
                flag = false;
            }
        }
        
        if(flag == true){
            passed ++;
        }
    }
}
