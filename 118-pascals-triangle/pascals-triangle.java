class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Integer> r = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    r.add(1);
                } else {
                    List<Integer> p = a.get(i - 1);
                    r.add(p.get(j - 1) + p.get(j));
                }
            }
            a.add(r);
        }
        return a;
    }
}