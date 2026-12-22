package irvine.oeis.a361;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A361431 Number of ways to write n^2 as an ordered sum of n^2 squares of integers.
 * @author Gregory Morse
 */
public class A361431 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A361431() {
    super(0, 2, 0, true, n -> Math.multiplyExact(n, n), n -> Math.multiplyExact(n, n));
  }
}
