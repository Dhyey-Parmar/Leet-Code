class Solution {
    public String reverseOnlyLetters(String s) {
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;

        while (i < j) {
            boolean flag1 = false;
            boolean flag2 = false;

            if ((arr[i] >= 'A' && arr[i] <= 'Z') ||
                (arr[i] >= 'a' && arr[i] <= 'z')) {
                flag1 = true;
            }

            if ((arr[j] >= 'A' && arr[j] <= 'Z') ||
                (arr[j] >= 'a' && arr[j] <= 'z')) {
                flag2 = true;
            }

            if (flag1 && flag2) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            } else if (flag1) {
                j--;
            } else if (flag2) {
                i++;
            } else {
                i++;
                j--;
            }
        }

        return new String(arr);
    }
}