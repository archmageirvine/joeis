package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254781 Number of (7+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two maximums of the central row and the central column and the two medians of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254781 extends ArraySelector {

  /** Construct the sequence. */
  public A254781() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 3, 7, 10, 14), 1, n -> new int[] {9, n + 2});
  }
}
