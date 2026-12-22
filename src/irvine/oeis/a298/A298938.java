package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298938 Number of ordered ways of writing n^3 as a sum of n squares of nonnegative integers.
 * @author Gregory Morse
 */
public class A298938 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298938() {
    super(0, 2, 0, false, n -> n, n -> Math.multiplyExact(Math.multiplyExact(n, n), n));
  }
}
