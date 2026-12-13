package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252322 Number of (n+2)X(1+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 3 or 6.
 * @author Gregory Morse
 */
public class A252322 extends ArraySelector {

  /** Construct the sequence. */
  public A252322() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x3b7, 0x3b7, 0x3b7, 0x3b7), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
