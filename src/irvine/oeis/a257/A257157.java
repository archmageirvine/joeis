package irvine.oeis.a257;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257157 Number of (4+2)X(n+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and column minus the sum of the minimums of the diagonal and antidiagonal nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A257157 extends ArraySelector {

  /** Construct the sequence. */
  public A257157() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, true, 2, 6, -9, -13), 1, n -> new int[] {6, n + 2});
  }
}
