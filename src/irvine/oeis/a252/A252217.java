package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252217 Number of (n+2)X(6+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 2 5 6 or 7.
 * @author Gregory Morse
 */
public class A252217 extends ArraySelector {

  /** Construct the sequence. */
  public A252217() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b1100011010, 0b1100011010, 0b1100011010, 0b1100011010), 1, n -> new int[] {n + 2, 8});
  }
}
