import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sum to target.
        
        Each number in candidates may only be used once in the combination.
        
        Note: The solution set must not contain duplicate combinations.
        
        
        
        Example 1:
        
        Input: candidates = [10,1,2,7,6,1,5], target = 8
        Output: 
        [
        [1,1,6],
        [1,2,5],
        [1,7],
        [2,6]
        ]
        Example 2:
        
        Input: candidates = [2,5,2,1,2], target = 5
        Output: 
        [
        [1,2,2],
        [5]
        ]
         */
        int[] candidates = { 10, 1, 2, 7, 6, 1, 5 };
        int target = 8;
        Solution solution = new Solution();
        List<List<Integer>> result = solution.combinationSum2(candidates, target);
        System.out.println("The combiation sum for the given input and target is: "+result);

    }
}
