package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254779 Number of (5+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two maximums of the central row and the central column and the two medians of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254779 extends ArraySelector {

  /** Construct the sequence. */
  public A254779() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 3, 7, 10, 14), 1, n -> new int[] {7, n + 2});
  }
}
