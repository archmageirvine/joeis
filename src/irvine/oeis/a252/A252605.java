package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;

/**
 * A252605 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 2 or 5.
 * @author Gregory Morse
 */
public class A252605 extends SparseLocalLineSumArray {

  /** Construct the sequence. */
  public A252605() {
    super(1, 3, 3, 3, 0b1011001, 0b1011001, 0b1011001, 0b1011001);
  }
}
