package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252053 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row and column sum not 1 3 6 or 8 and every diagonal and antidiagonal sum 1 3 6 or 8.
 * @author Gregory Morse
 */
public class A252053 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252053() {
    super(4, 0b1010110101, 0b1010110101, 0b101001010, 0b101001010);
  }
}
