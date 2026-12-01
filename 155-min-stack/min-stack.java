class MinStack {
    class Pair{
        int el,mini;
        Pair(int el,int mini){
            this.el=el;
            this.mini=mini;
        }
    }
    Stack<Pair> st;
    public MinStack() {
        st= new Stack<>();
    }
    
    public void push(int value) {
        if(st.size()>0)
        st.push(new Pair(value,Math.min(value,st.peek().mini)));
        else
        st.push(new Pair(value,value));
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek().el;
    }
    
    public int getMin() {
        return st.peek().mini;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */