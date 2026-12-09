package irvine.oeis.a257;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257207 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock sum of the two sums of the diagonal and antidiagonal minus the two minimums of the central column and central row nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A257207 extends ArraySelector {

  /** Construct the sequence. */
  public A257207() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, -1, -5, 12, 16), 1, n -> new int[] {n + 2, 8});
  }
}
