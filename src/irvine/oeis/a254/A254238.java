package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254238 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal minimum nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A254238 extends ArraySelector {

  /** Construct the sequence. */
  public A254238() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.SUM, Statistic.MINIMUM, false, false), 1, n -> new int[] {n + 2, 6});
  }
}
