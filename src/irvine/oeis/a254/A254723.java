package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254723 Number of (n+2)X(3+2) 0..1 arrays with every 3X3 subblock sum of the two maximums of the central row and the central column and the two medians of the diagonal and antidiagonal nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254723 extends ArraySelector {

  /** Construct the sequence. */
  public A254723() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 3, 7, 10, 14), 1, n -> new int[] {n + 2, 5});
  }
}
