package irvine.oeis.a259;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A259008 Number of (3+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and column plus the two sums of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A259008 extends ArraySelector {

  /** Construct the sequence. */
  public A259008() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 2, 6, 12, 16), 1, n -> new int[] {5, n + 2});
  }
}
