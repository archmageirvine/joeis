package irvine.oeis.a186;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186623 Number of (n+2)X4 0..2 arrays with 3X3 subblock sums nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A186623 extends ArraySelector {

  /** Construct the sequence. */
  public A186623() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 3, false, 17), 1, n -> new int[] {n + 2, 4});
  }
}
