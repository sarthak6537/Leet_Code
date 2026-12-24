import java.util.Stack;

class Solution {
    public int[] dailyTemperatures(int[] temperature) {
    //   Stack<Integer> st = new Stack<>();
    //   int n = temp.length;
    //   int[] result = new int[n];
    //  for (int i = n - 1; i >= 0; i--) {

    // while (!st.isEmpty() && temp[i] >= temp[st.peek()]) {
    //     st.pop();
    // }

    // if (!st.isEmpty()) {
    //     result[i] = st.peek() - i;
    // } else {
    //     result[i] = 0;
    // }

    // st.push(i);

    //   }
    //   return result;



        int n = temperature.length;
      int[] ans = new int[n];

      Stack<Integer> st = new Stack<>();

      for (int i = 0; i < n; i++) {

            while (!st.isEmpty() &&
                   temperature[i] > temperature[st.peek()]) {

                int index = st.pop();

                ans[index] = i - index;
            }

            st.push(i);
        }

        return ans;
    }
}