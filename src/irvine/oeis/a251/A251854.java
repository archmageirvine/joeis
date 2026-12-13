package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251854 Number of (n+2) X (1+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3 X 3 subblock summing to 4 or more.
 * @author Gregory Morse
 */
public class A251854 extends ArraySelector {

  /** Construct the sequence. */
  public A251854() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0xf, 0xf, 0xf, 0xf), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
