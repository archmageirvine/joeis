package irvine.oeis.a258;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258516 Number of (6+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the diagonal and antidiagonal minus the sum of the medians of the central row and column nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A258516 extends ArraySelector {

  /** Construct the sequence. */
  public A258516() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, -2, -6, 10, 14), 1, n -> new int[] {8, n + 2});
  }
}
