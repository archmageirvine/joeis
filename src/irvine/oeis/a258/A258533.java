package irvine.oeis.a258;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258533 Number of (4+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two maximums of the central row and central column plus the two minimums of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A258533 extends ArraySelector {

  /** Construct the sequence. */
  public A258533() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 3, 7, 9, 13), 1, n -> new int[] {6, n + 2});
  }
}
