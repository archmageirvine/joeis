package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254558 Number of (6+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum minus antidiagonal minimum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254558 extends ArraySelector {

  /** Construct the sequence. */
  public A254558() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, -13), 1, n -> new int[] {8, n + 2});
  }
}
