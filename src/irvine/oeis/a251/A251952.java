package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251952 Number of (n+2) X (2+2) 0..2 arrays with no row, column, diagonal or antidiagonal in any 3 X 3 subblock summing to 3.
 * @author Gregory Morse
 */
public class A251952 extends ArraySelector {

  /** Construct the sequence. */
  public A251952() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x77, 0x77, 0x77, 0x77), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
