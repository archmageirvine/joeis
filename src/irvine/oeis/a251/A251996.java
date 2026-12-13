package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251996 Number of (n+2)X(4+2) 0..3 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 2 4 5 or 7.
 * @author Gregory Morse
 */
public class A251996 extends ArraySelector {

  /** Construct the sequence. */
  public A251996() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x34b, 0x34b, 0x34b, 0x34b), 3, 3, n -> new int[] {n + 2, 6}, true);
  }
}
