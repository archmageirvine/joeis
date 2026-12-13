package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251645 Number of (n+2) X (1+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3 X 3 subblock summing to 0 2 4 5 7 or 9.
 * @author Gregory Morse
 */
public class A251645 extends ArraySelector {

  /** Construct the sequence. */
  public A251645() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x14a, 0x14a, 0x14a, 0x14a), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
