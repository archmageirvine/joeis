package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252320 Number of (n+2)X(7+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 1 3 6 or 7.
 * @author Gregory Morse
 */
public class A252320 extends ArraySelector {

  /** Construct the sequence. */
  public A252320() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1100110100, 0b1100110100, 0b1100110100, 0b1100110100), 1, n -> new int[] {n + 2, 9});
  }
}
