package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254584 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and the central column and the two maximums of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254584 extends ArraySelector {

  /** Construct the sequence. */
  public A254584() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 2, 6, 11, 15), 1, n -> new int[] {n + 2, 8});
  }
}
