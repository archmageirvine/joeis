package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252368 Number of (n+2)X(7+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252368 extends ArraySelector {

  /** Construct the sequence. */
  public A252368() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b1100100101, 0b1100100101, 0b1100100101, 0b1100100101), 1, n -> new int[] {n + 2, 9});
  }
}
