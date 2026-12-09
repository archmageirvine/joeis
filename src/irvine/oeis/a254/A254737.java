package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254737 Number of (n+2) X (2+2) 0..1 arrays with every 3 X 3 subblock sum of the two medians of the central row and column minus the sum of the minimums of the diagonal and antidiagonal nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254737 extends ArraySelector {

  /** Construct the sequence. */
  public A254737() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 2, 6, -9, -13), 1, n -> new int[] {n + 2, 4});
  }
}
