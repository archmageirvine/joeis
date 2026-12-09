package irvine.oeis.a258;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258904 Number of (n+2)X(2+2) 0..1 arrays with every 3X3 subblock diagonal median plus antidiagonal median nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A258904 extends ArraySelector {

  /** Construct the sequence. */
  public A258904() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MEDIAN, Statistic.MEDIAN, false, false), 1, n -> new int[] {n + 2, 4});
  }
}
