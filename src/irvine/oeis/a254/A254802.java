package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254802 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock diagonal sum minus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254802 extends ArraySelector {

  /** Construct the sequence. */
  public A254802() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, -14), 1, n -> new int[] {n + 2, 8});
  }
}
