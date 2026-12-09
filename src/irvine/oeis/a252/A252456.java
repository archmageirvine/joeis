package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252456 Number of (n+2)X(7+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 2 4 6 or 7.
 * @author Gregory Morse
 */
public class A252456 extends ArraySelector {

  /** Construct the sequence. */
  public A252456() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1100101010, 0b1100101010, 0b1100101010, 0b1100101010), 1, n -> new int[] {n + 2, 9});
  }
}
