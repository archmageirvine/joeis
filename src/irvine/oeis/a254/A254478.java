package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254478 Number of (n+2) X (3+2) 0..1 arrays with every 3 X 3 subblock diagonal sum minus antidiagonal minimum nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254478 extends ArraySelector {

  /** Construct the sequence. */
  public A254478() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 12, -13), 1, n -> new int[] {n + 2, 5});
  }
}
