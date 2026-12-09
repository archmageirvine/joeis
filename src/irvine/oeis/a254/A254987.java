package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254987 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the diagonal and antidiagonal minus the sum of the minimums of the central row and column nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254987 extends ArraySelector {

  /** Construct the sequence. */
  public A254987() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, -1, -5, 10, 14), 1, n -> new int[] {n + 2, 8});
  }
}
