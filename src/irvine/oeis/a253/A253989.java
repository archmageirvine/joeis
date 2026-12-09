package irvine.oeis.a253;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253989 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock diagonal median plus antidiagonal median nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A253989 extends ArraySelector {

  /** Construct the sequence. */
  public A253989() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MEDIAN, Statistic.MEDIAN, false, true), 1, n -> new int[] {n + 2, 6});
  }
}
