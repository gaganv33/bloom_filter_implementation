import bloom_filter.BloomFilter;

import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        BloomFilter bloomFilter = new BloomFilter(0.05);
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("Do you want to continue? ");
            String response_continue = sc.nextLine();
            if(response_continue.equals("N")) return;
            System.out.println("Enter the key: ");
            String key = sc.nextLine();
            System.out.println("Do you want to add or check if it is visited: ");
            String operation = sc.nextLine();
            if(operation.equals("add")) bloomFilter.addElement(key);
            else {
                if(bloomFilter.isDataViewed(key)) System.out.printf("They key: %s is viewed\n", key);
                else System.out.printf("The key: %s is not viewed\n", key);
            }
        }
    }
}
