package irvine.oeis.a186;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186834 Number of (n+2)X5 binary arrays with 3X3 subblock sums nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A186834 extends ArraySelector {

  /** Construct the sequence. */
  public A186834() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 17), 1, n -> new int[] {n + 2, 5});
  }
}
