package irvine.oeis.a258;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258520 Number of (n+2)X(2+2) 0..1 arrays with every 3X3 subblock sum of the two sums of the diagonal and antidiagonal minus the two sums of the central column and central row nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A258520 extends ArraySelector {

  /** Construct the sequence. */
  public A258520() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, -4, -8, 12, 16), 1, n -> new int[] {n + 2, 4});
  }
}
