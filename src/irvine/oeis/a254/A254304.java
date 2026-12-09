package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254304 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock sum of the two maximums of the diagonal and antidiagonal minus the sum of the minimums of the central row and column nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254304 extends ArraySelector {

  /** Construct the sequence. */
  public A254304() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, -1, -5, 11, 15), 1, n -> new int[] {n + 2, 8});
  }
}
