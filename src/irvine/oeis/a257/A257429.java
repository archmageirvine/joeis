package irvine.oeis.a257;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257429 Number of (4+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal minimum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A257429 extends ArraySelector {

  /** Construct the sequence. */
  public A257429() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.SUM, Statistic.MINIMUM, false, true), 1, n -> new int[] {6, n + 2});
  }
}
