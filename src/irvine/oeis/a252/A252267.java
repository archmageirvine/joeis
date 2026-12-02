package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252267 Number of (n+2) X (6+2) 0..3 arrays with every 3 X 3 subblock row, column, diagonal and antidiagonal sum not equal to 2 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252267 extends ArraySelector {

  /** Construct the sequence. */
  public A252267() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b1100100011, 0b1100100011, 0b1100100011, 0b1100100011), 1, n -> new int[] {n + 2, 8});
  }
}
