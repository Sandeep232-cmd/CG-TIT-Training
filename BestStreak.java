public class BestStreak {
    public static void main(String[] args){
        int [] profit = {-2,1,-3,4,-1,2,1,-5};
        int best = profit[0];

        for(int i = 0; i<profit.length; i++){
            int sum = 0;
            for(int j =i; j<profit.length; j++){
                sum = sum+ profit[j];
                if(sum > best)
                    best = sum;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + best);
    }
}
