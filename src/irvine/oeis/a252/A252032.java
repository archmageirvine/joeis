package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;

/**
 * A252032 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 2 or 4.
 * @author Gregory Morse
 */
public class A252032 extends SparseLocalLineSumArray {

  /** Construct the sequence. */
  public A252032() {
    super(1, 3, 3, 3, 0b1101010, 0b1101010, 0b1101010, 0b1101010);
  }
}
