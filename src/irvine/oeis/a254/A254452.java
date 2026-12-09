package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254452 Number of (n+2)X(3+2) 0..1 arrays with every 3X3 subblock diagonal maximum minus antidiagonal median nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254452 extends ArraySelector {

  /** Construct the sequence. */
  public A254452() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MEDIAN, true, false), 1, n -> new int[] {n + 2, 5});
  }
}
