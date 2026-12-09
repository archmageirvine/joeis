package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254486 Number of (n+2)X(3+2) 0..1 arrays with every 3X3 subblock diagonal maximum plus antidiagonal minimum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254486 extends ArraySelector {

  /** Construct the sequence. */
  public A254486() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MINIMUM, false, true), 1, n -> new int[] {n + 2, 5});
  }
}
