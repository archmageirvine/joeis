package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252029 Number of (n+2)X(5+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 2 or 4.
 * @author Gregory Morse
 */
public class A252029 extends ArraySelector {

  /** Construct the sequence. */
  public A252029() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b1101010, 0b1101010, 0b1101010, 0b1101010), 1, n -> new int[] {n + 2, 7});
  }
}
