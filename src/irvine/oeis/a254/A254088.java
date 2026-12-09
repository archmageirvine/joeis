package irvine.oeis.a254;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254088 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock diagonal maximum minus antidiagonal maximum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A254088 extends ArraySelector {

  /** Construct the sequence. */
  public A254088() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MAXIMUM, true, true), 1, n -> new int[] {n + 2, 6});
  }
}
