import java.util.LinkedList;
import java.util.Queue;
class Solution 
{
  public int findTheWinner(int n, int k) 
  {
    Queue<Integer> circle = new LinkedList<>();
    for (int i = 1; i <= n; i++) 
      circle.add(i);
    while (circle.size() > 1) 
    {
      for (int i = 0; i < k - 1; i++) 
      {
        int friendToMove = circle.poll(); 
        circle.add(friendToMove);       
      }
      circle.poll();
    }
    return circle.peek();
  }
  public static void main(String args[]) 
  {
    Solution sol = new Solution();
    int n1 = 5, k1 = 2;
    System.out.println("Input: n = 5, k = 2");
    System.out.println("Output: " + sol.findTheWinner(n1, k1)); 
    System.out.println("---");
  }
}
