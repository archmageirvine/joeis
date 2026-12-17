package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252075 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 3 or 4.
 * @author Gregory Morse
 */
public class A252075 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252075() {
    super(3, 0b1100110, 0b1100110, 0b1100110, 0b1100110);
  }
}
