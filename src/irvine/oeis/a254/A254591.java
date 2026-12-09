package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254591 Number of (6+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and the central column and the two maximums of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254591 extends ArraySelector {

  /** Construct the sequence. */
  public A254591() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 2, 6, 11, 15), 1, n -> new int[] {8, n + 2});
  }
}
