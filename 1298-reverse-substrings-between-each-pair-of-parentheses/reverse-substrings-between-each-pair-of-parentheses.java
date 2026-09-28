class Solution {
    public String reverseParentheses(String s) {

        Stack<Integer> stack = new Stack<Integer>();
        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == '(') {
                stack.push(i);

            } else if (arr[i] == ')') {

                int left = stack.pop() + 1;
                int right = i - 1;

                // Reverse characters inside ()
                while (left < right) {
                    char temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;

                    left++;
                    right--;
                }
            }
        }

        // Remove brackets
        StringBuilder result = new StringBuilder();

        for (char c : arr) {
            if (c != '(' && c != ')') {
                result.append(c);
            }
        }

        return result.toString();
    }
}