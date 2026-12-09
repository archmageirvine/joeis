package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252406 Number of (n+2)X(7+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 2 3 4 6 or 7 and every 3X3 column and antidiagonal sum not equal to 2 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252406 extends ArraySelector {

  /** Construct the sequence. */
  public A252406() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b11011100, 0b1100100011, 0b11011100, 0b1100100011), 1, n -> new int[] {n + 2, 9});
  }
}
