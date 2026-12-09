package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254392 Number of (3+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal maximum plus antidiagonal maximum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254392 extends ArraySelector {

  /** Construct the sequence. */
  public A254392() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MAXIMUM, false, true), 1, n -> new int[] {5, n + 2});
  }
}
