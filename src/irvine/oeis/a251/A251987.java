package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251987 Number of (n+2)X(3+2) 0..2 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 1 or 5.
 * @author Gregory Morse
 */
public class A251987 extends ArraySelector {

  /** Construct the sequence. */
  public A251987() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x5d, 0x5d, 0x5d, 0x5d), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
