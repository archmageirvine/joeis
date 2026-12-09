package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254357 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and the central column and the two maximums of the diagonal and antidiagonal nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254357 extends ArraySelector {

  /** Construct the sequence. */
  public A254357() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 2, 6, 11, 15), 1, n -> new int[] {n + 2, 6});
  }
}
