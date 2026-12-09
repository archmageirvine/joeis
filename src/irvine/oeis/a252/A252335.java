package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252335 Number of (n+2)X(n+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 2 3 or 4.
 * @author Gregory Morse
 */
public class A252335 extends ArraySelector {

  /** Construct the sequence. */
  public A252335() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 3, 0b1100011, 0b1100011, 0b1100011, 0b1100011), 1, n -> new int[] {n + 2, n + 2});
  }
}
