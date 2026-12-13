package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252588 Number of (n+2)X(2+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 0 1 2 7 8 or 9.
 * @author Gregory Morse
 */
public class A252588 extends ArraySelector {

  /** Construct the sequence. */
  public A252588() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x78, 0x78, 0x78, 0x78), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
