package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298330 Number of ordered ways of writing n^2 as a sum of n squares of positive integers.
 * @author Gregory Morse
 */
public class A298330 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298330() {
    super(0, 2, 1, false, n -> n, n -> Math.multiplyExact(n, n));
  }
}
