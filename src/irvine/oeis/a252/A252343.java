package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;

/**
 * A252343 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 2 3 or 4.
 * @author Gregory Morse
 */
public class A252343 extends SparseLocalLineSumArray {

  /** Construct the sequence. */
  public A252343() {
    super(1, 3, 3, 3, 0b1100011, 0b1100011, 0b1100011, 0b1100011);
  }
}
