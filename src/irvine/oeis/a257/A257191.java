package irvine.oeis.a257;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257191 Number of (3+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the diagonal and antidiagonal minus the sum of the minimums of the central row and column nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A257191 extends ArraySelector {

  /** Construct the sequence. */
  public A257191() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, -1, -5, 10, 14), 1, n -> new int[] {5, n + 2});
  }
}
