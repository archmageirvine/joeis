package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252369 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252369 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252369() {
    super(4, 0b1100100101, 0b1100100101, 0b1100100101, 0b1100100101);
  }
}
