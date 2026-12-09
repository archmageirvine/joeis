package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254025 Number of (6+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254025 extends ArraySelector {

  /** Construct the sequence. */
  public A254025() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, 14), 1, n -> new int[] {8, n + 2});
  }
}
