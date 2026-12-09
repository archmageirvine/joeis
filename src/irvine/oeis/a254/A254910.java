package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254910 Number of (4+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two sums of the diagonal and antidiagonal minus the two minimums of the central column and central row nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254910 extends ArraySelector {

  /** Construct the sequence. */
  public A254910() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, -1, -5, 12, 16), 1, n -> new int[] {6, n + 2});
  }
}
