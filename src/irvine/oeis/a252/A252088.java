package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;

/**
 * A252088 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 3 or 4.
 * @author Gregory Morse
 */
public class A252088 extends SparseLineSumArray {

  /** Construct the sequence. */
  public A252088() {
    super(3, 0b1100101, 0b1100101, 0b1100101, 0b1100101);
  }
}
