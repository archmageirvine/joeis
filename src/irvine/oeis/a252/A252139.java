package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252139 T(n,k)=Number of (n+2)X(k+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252139 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252139() {
    super(4, 0b1100100110, 0b1100100110, 0b1100100110, 0b1100100110);
  }
}
