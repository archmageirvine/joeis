package irvine.oeis.a257;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257183 Number of (n+2)X(2+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the diagonal and antidiagonal minus the sum of the minimums of the central row and column nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A257183 extends ArraySelector {

  /** Construct the sequence. */
  public A257183() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, -1, -5, 10, 14), 1, n -> new int[] {n + 2, 4});
  }
}
