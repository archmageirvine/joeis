package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254026 Number of (7+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254026 extends ArraySelector {

  /** Construct the sequence. */
  public A254026() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, 14), 1, n -> new int[] {9, n + 2});
  }
}
