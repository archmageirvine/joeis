package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298939 Number of ordered ways of writing n^3 as a sum of n squares of positive integers.
 * @author Gregory Morse
 */
public class A298939 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298939() {
    super(0, 2, 1, false, n -> n, n -> Math.multiplyExact(Math.multiplyExact(n, n), n));
  }
}
