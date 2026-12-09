package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254800 Number of (n+2) X (4+2) 0..1 arrays with every 3 X 3 subblock diagonal sum minus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254800 extends ArraySelector {

  /** Construct the sequence. */
  public A254800() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, -14), 1, n -> new int[] {n + 2, 6});
  }
}
