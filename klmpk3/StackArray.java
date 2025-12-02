public class StackArray {
    int top = -1;
    int[] data = new int[5]; // kapasitas stack = 5

    // Menambah elemen ke stack
    void push(int x) {
        // untuk ngecek apakah stacknya penuh atau tidak
        if (top == data.length - 1) {
            System.out.println("Stack penuh!");
            return;
        }
        data[++top] = x;
        // data[top + 1]  = 10
        // data[-1 + 1] = 10
        // data[0] =10
        System.out.println("Push: " + x); 
    }

    // Menghapus elemen dari stack
    int pop() {
        if (top == -1) {
            System.out.println("Stack kosong!");
            return -1;
        }
        int val = data[top--];
        //val = data[0] = 10
        //val = data[0-1]
        //val = data[-1]
        System.out.println("Pop: " + val);
        return val;
    }

    // Melihat elemen paling atas
    int peek() {
        if (top == -1) {
            System.out.println("Stack kosong!");
            return -1;
        }
        return data[top];
        
    }

    //melihat seluruh stack
    void printStack() {
        for (int i = 0; i < data.length; i++) {
            System.out.println("data[" + i + "] = " + data[i]);
        }



    }

    public static void main(String[] args) {
        StackArray s = new StackArray();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        System.out.println("----------------Data Stack Array---------------------");
        s.printStack();
     
     
        System.out.println("Top sebelum pop: " + s.peek());
        s.pop();
        System.out.println("Top setelah pop: " + s.peek()); 
    }
}