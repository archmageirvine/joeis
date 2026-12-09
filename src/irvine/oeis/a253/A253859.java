package irvine.oeis.a253;

import irvine.oeis.MonotoneDiagonalBlockArray;
import irvine.oeis.MonotoneDiagonalBlockArray.Statistic;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253859 Number of (n+2)X(4+2) 0..1 arrays with every 3X3 subblock diagonal maximum plus antidiagonal minimum nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A253859 extends ArraySelector {

  /** Construct the sequence. */
  public A253859() {
    super(1, new MonotoneDiagonalBlockArray(Statistic.MAXIMUM, Statistic.MINIMUM, false, false), 1, n -> new int[] {n + 2, 6});
  }
}
