import java.util.Arrays;

public class HashMapAwesomeness {
    public static void main(String args[]) {
        String s = new String("anagram");
        String t = new String("margana");

        if(s.length() != t.length()) System.out.println("False");
        int[] store = new int[26];

        for(int i=0; i<s.length(); i++) {
            System.out.println(Arrays.toString(store));
            System.out.println("Store element 1: " + store[i]);
            store[s.charAt(i) - 'a']++;
            // 1: store[0] goes from 0 to 1
            // 2: store[13] goes from 0 to 1
            System.out.println("s.charAt(i) - 'a': " + (s.charAt(i) - 'a'));
            System.out.println("Store element 2: " + store[i]);
            store[t.charAt(i) - 'a']--;
            // 1: store[12] goes from 0 to -1
            // 2: store[0] goes from 1 to 0
            System.out.println("t.charAt(i) - 'a': " + (t.charAt(i) - 'a'));
            System.out.println("Store element 3: " + store[i]);
            System.out.println("New letter scanning");
            System.out.println(Arrays.toString(store));
        }

        for(int n : store) if (n != 0) System.out.println("False");

        System.out.println("True");
    }
}