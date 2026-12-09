package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254805 Number of (2+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum minus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254805 extends ArraySelector {

  /** Construct the sequence. */
  public A254805() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.SUM, Statistic.MEDIAN, true, true), 1, n -> new int[] {4, n + 2});
  }
}
