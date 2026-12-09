package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254018 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254018 extends ArraySelector {

  /** Construct the sequence. */
  public A254018() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, 14), 1, n -> new int[] {n + 2, 8});
  }
}
