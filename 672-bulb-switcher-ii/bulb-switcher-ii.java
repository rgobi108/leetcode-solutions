import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 3);

        HashSet<String> gobi = new HashSet<String>();

        int arr[] = new int[n];
        int m = n - 1;

        // Initially all bulbs are ON
        while (m >= 0) {
            arr[m] = 1;
            m--;
        }

        gobi.add(Arrays.toString(arr));

        while (presses > 0) {

            HashSet<String> next = new HashSet<String>();

            for (String s : gobi) {

                // Convert String back into array
                String[] values = s.replace("[", "")
                                   .replace("]", "")
                                   .split(", ");

                int temp[] = new int[n];

                for (int i = 0; i < n; i++) {
                    temp[i] = Integer.parseInt(values[i]);
                }

                // Apply all four buttons independently
                next.add(Arrays.toString(buttonone(temp.clone())));
                next.add(Arrays.toString(buttontwo(temp.clone())));
                next.add(Arrays.toString(buttonthree(temp.clone())));
                next.add(Arrays.toString(buttonfour(temp.clone())));
            }

            gobi = next;
            presses--;
        }

        return gobi.size();
    }

    // Button 1: Flip all bulbs
    int[] buttonone(int arr[]) {
        int m = arr.length - 1;

        while (m >= 0) {
            arr[m] = 1 - arr[m];
            m--;
        }

        return arr;
    }

    // Button 2: Flip even-numbered bulbs
    int[] buttontwo(int arr[]) {
        int m = arr.length - 1;

        while (m >= 0) {
            if ((m + 1) % 2 == 0) {
                arr[m] = 1 - arr[m];
            }
            m--;
        }

        return arr;
    }

    // Button 3: Flip odd-numbered bulbs
    int[] buttonthree(int arr[]) {
        int m = arr.length - 1;

        while (m >= 0) {
            if ((m + 1) % 2 != 0) {
                arr[m] = 1 - arr[m];
            }
            m--;
        }

        return arr;
    }

    // Button 4: Flip bulbs with label 3k + 1
    int[] buttonfour(int arr[]) {
        int m = arr.length - 1;

        while (m >= 0) {
            if (m % 3 == 0) {
                arr[m] = 1 - arr[m];
            }
            m--;
        }

        return arr;
    }
}