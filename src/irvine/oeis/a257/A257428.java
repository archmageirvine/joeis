package irvine.oeis.a257;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257428 Number of (3+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal sum plus antidiagonal minimum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A257428 extends ArraySelector {

  /** Construct the sequence. */
  public A257428() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.SUM, Statistic.MINIMUM, false, true), 1, n -> new int[] {5, n + 2});
  }
}
