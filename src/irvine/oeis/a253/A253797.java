package irvine.oeis.a253;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253797 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock diagonal maximum plus antidiagonal median nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A253797 extends ArraySelector {

  /** Construct the sequence. */
  public A253797() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MEDIAN, false, false), 1, n -> new int[] {n + 2, 6});
  }
}
