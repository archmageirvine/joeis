package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254739 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and column minus the sum of the minimums of the diagonal and antidiagonal nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254739 extends ArraySelector {

  /** Construct the sequence. */
  public A254739() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 2, 6, -9, -13), 1, n -> new int[] {n + 2, 6});
  }
}
