package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254191 Number of (3+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal maximum plus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254191 extends ArraySelector {

  /** Construct the sequence. */
  public A254191() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MEDIAN, false, true), 1, n -> new int[] {5, n + 2});
  }
}
