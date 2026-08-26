public class ArrayReverse {
    public static void main(String[] args) {
        String[] colors = {"Hotpink", "Limegreen", "Fushia", "Darkwood", "Green"};

        int left = 0;
        int right = colors.length - 1;
        // Loop until we are in the middle
        while(left < right) {
            // Swap
            String temp = colors[left];
            colors[left] = colors[right];
            colors[right] = temp;

            // Advance the pointers inward
            left++;
            right--;
        }

        // Print the array 
        for(int i = 0; i < colors.length; i++) {
            System.out.println(colors[i]);
        }
    }
}
