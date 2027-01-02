import java.util.*;
class CombinationSum39 {
    public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> result = new ArrayList<>();
        find(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }
    void find(int[] a, int target, int index, List<Integer> current, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(current));
            return;
        }
        if(target<0||index==a.length){
            return;
        }
        current.add(a[index]);
        find(a, target-a[index], index, current, result);
        
        current.remove(current.size()-1);
        find(a, target, index+1, current, result);
    }
}
