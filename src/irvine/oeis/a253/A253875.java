package irvine.oeis.a253;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253875 Number of (5+2)X(n+2) 0..1 arrays with every 3X3 subblock diagonal maximum minus antidiagonal minimum nondecreasing horizontally, vertically and ne-to-sw antidiagonally.
 * @author Gregory Morse
 */
public class A253875 extends ArraySelector {

  /** Construct the sequence. */
  public A253875() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MINIMUM, true, true), 1, n -> new int[] {7, n + 2});
  }
}
