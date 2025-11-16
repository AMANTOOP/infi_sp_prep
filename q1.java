// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static void main(String[] args) {
        int N = 4;
        
        int arr[] = new int[N-1];
        for(int i=0;i<N-1;i++){
            arr[i] = i + 1;
        }
        
        for(int i=1;i<N-1;i++){
            arr[i] = arr[i - 1] * arr[i];
        }
        
        for(int i=N-2;i>=0;i--){
            if(arr[i] % N == 1){
                System.out.println(i + 1);
                return;
            }
        }
        return;
    }
}
