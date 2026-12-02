package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252064 Number of (n+2)X(7+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 2 or 4.
 * @author Gregory Morse
 */
public class A252064 extends ArraySelector {

  /** Construct the sequence. */
  public A252064() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b1101001, 0b1101001, 0b1101001, 0b1101001), 1, n -> new int[] {n + 2, 9});
  }
}
