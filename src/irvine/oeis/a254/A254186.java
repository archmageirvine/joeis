package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254186 Number of (n+2)X(5+2) 0..1 arrays with every 3X3 subblock diagonal maximum plus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254186 extends ArraySelector {

  /** Construct the sequence. */
  public A254186() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MEDIAN, false, true), 1, n -> new int[] {n + 2, 7});
  }
}
