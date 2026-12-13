package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251677 Number of (n+2)X(3+2) 0..2 arrays with no row, column, diagonal or antidiagonal in any 3X3 subblock summing to 2 or 4.
 * @author Gregory Morse
 */
public class A251677 extends ArraySelector {

  /** Construct the sequence. */
  public A251677() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x6b, 0x6b, 0x6b, 0x6b), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
