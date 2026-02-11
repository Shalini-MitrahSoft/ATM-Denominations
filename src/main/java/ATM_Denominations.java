import java.util.*;

public class ATM_Denominations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        int[] denominations = {2000, 500, 200, 100};
        Map<Integer, Integer> map = new HashMap<>();

        if(amount <= 0 || amount % 100 !=0 ){
            System.out.println("Invalid request");
            return;

        }
        for(int i=0; i < denominations.length; i++){
             int d = denominations[i];
             int count = amount /d;
             if (count > 0) {

                 map.put(d, count);
                 amount = amount % d;
             }
         }
        System.out.println("Amounts dispensed: ");
         for(Map.Entry<Integer,Integer> e : map.entrySet()){
             System.out.println(e.getKey() + " -> " +e.getValue());
         }
    }
}
