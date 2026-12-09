package irvine.oeis.a254;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254240 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal minimum nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254240 extends ArraySelector {

  /** Construct the sequence. */
  public A254240() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 12, 13), 1, n -> new int[] {n + 2, 8});
  }
}
