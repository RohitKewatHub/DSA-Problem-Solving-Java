package BitManipulation;
public class BitManipulation {
    // get Ith Bit 
    public static int getIthBit(int n, int i) {
        int bitmask = 1 << i;

        if ((n & bitmask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    // set Ith bit 
    public static int setIthBit(int n, int i) {
        int bitMask = 1 << i;

        return n | bitMask;
    }
 
    //clear Ith bit  
    public static int clearIthBit(int n, int i) {
        int bitMask = ~(1 << i);
        return n & bitMask;
    }

    // update ith bit // 
    public static int updateIthBit(int n, int i, int newBit) {
        // M1
        /*  if (newBit == 0) {
          return clearIthBit(n, i);
        } else {
          return setIthBit(n, i);
        } */

        // M2
        n = clearIthBit(n, i);
        int bitmask = newBit << i;
        return n | bitmask;

    }
    
    // clear last i bits 
    public static int clearIbit(int n, int i) {
        int bitMask = (~0) << i;
        return n & bitMask;
    }
    
    // clear range of bits 
    public static int clearBitsinRange(int n, int i, int j) {
        int a = (~0) << (j + 1);
        int b = (1 << i) - 1;
        int bitMask = a | b;
        return n & bitMask;
    }

    // count set bits 
    public static int countSetbits(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }
    
    // Fast exponantiation 
    public static int fastExpo(int a, int n) {
        int ans = 1;

        while (n > 0) {
            if ((n & 1) != 0) { // check LSB
                ans = ans * a;
            }
            a = a * a;
            n = n >> 1;
        }
        return ans;
    }
    
    // find out XOR  of number 
    public static int xor(int x, int  y) {
        return x ^ y;
    }
   
   
    public static void main(String[] args) {
      //  System.out.println(fastExpo(4,3)); 
      // System.out.println(xor(4));
     System.out.println( xor(2,3) );
    }
    
}
