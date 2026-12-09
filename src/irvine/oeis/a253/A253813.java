package irvine.oeis.a253;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253813 Number of (n+2)X(1+2) 0..1 arrays with every 3X3 subblock diagonal sum minus antidiagonal median nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A253813 extends ArraySelector {

  /** Construct the sequence. */
  public A253813() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.SUM, Statistic.MEDIAN, true, false), 1, n -> new int[] {n + 2, 3});
  }
}
