class Solution {
    public String trafficSignal(int timer) {
        if (timer == 30)
            return "Orange";
        if (timer == 0)
            return "Green";
        if (30 < timer && timer <= 90)
            return "Red";
        return "Invalid";
    }
}