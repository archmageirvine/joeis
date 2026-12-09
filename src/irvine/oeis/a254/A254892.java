package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254892 Number of (n+2) X (6+2) 0..1 arrays with every 3 X 3 subblock diagonal sum plus antidiagonal median nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254892 extends ArraySelector {

  /** Construct the sequence. */
  public A254892() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 12, 14), 1, n -> new int[] {n + 2, 8});
  }
}
