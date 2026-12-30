class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Long> hm = Arrays.stream(arr).collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        return Arrays.stream(arr).filter(s -> hm.get(s) == 1).skip(k - 1).findFirst().orElse("");
    }
}