package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251834 Number of (n+2)X(5+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 3 4 5 or 6.
 * @author Gregory Morse
 */
public class A251834 extends ArraySelector {

  /** Construct the sequence. */
  public A251834() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x387, 0x387, 0x387, 0x387), 3, 3, n -> new int[] {n + 2, 7}, true);
  }
}
