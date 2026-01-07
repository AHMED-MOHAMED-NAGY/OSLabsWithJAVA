public class gFBankers {
    int n = 5 ; // Number of processes
    int m = 3 ; // Number of resources
    int needed[][] = new int[n][m];
    int max[][];
    int avail[];
    int allot[][];
    int safeSeq[] = new int[n];

    void initialize() {
        // Example initialization (can be modified as needed)
        avail = new int[]{3, 3, 2};
        allot = new int[][]{
            {0, 1, 0},  // P0
            {2, 0, 0},  // P1
            {3, 0, 2},  // P2
            {2, 1, 1},  // P3
            {0, 0, 2}   // P4
        };
        max = new int[][]{
            {7, 5, 3},  // P0
            {3, 2, 2},  // P1
            {9, 0, 2},  // P2
            {2, 2, 2},  // P3
            {4, 3, 3}   // P4
        };
    }
    
    void calculateNeeded() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                needed[i][j] = max[i][j] - allot[i][j];
            }
        }
    }
    void isSafe() {
        // Implementation of the safety algorithm would go here
        int count = 0;
        boolean visited[] = new boolean[n];
        for (int i = 0; i < n; i++) {
            visited[i] = false;
        }
        int work[] = new int[m];
        for (int i = 0; i < m; i++) {
            work[i] = avail[i];
        }
        while(count < n){
            boolean flag = false;
            for(int p = 0; p < n; p++){
                if(visited[p] == false){
                    int j;
                    for(j = 0; j < m; j++){
                        if(needed[p][j] > work[j])
                            break;
                    }
                    if(j == m){
                        for(int k = 0; k < m; k++){
                            work[k] += allot[p][k];
                        }
                        safeSeq[count++] = p;
                        visited[p] = true;
                        flag = true;
                    }
                }
            }
            if(flag == false){
                break;
            }
        }
        if(count < n){
            System.out.println("System is not in safe state");
        } else {
            System.out.println("System is in safe state.");
            System.out.print("Safe sequence is: ");
            for (int i = 0; i < n; i++) {
                System.out.print("p"+safeSeq[i] + " -> ");
            }
        }
    }

    public static void main(String[] args) {
        gFBankers gb = new gFBankers();
        gb.initialize();
        gb.calculateNeeded();
        gb.isSafe();
        // Further implementation of the Banker's Algorithm would go here
    }

}
