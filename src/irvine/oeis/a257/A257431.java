package irvine.oeis.a257;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257431 Number of (6+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal minimum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A257431 extends ArraySelector {

  /** Construct the sequence. */
  public A257431() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 12, 13), 1, n -> new int[] {8, n + 2});
  }
}
