package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298936 Number of ordered ways of writing n^2 as a sum of n nonnegative cubes.
 * @author Gregory Morse
 */
public class A298936 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298936() {
    super(0, 3, 0, false, n -> n, n -> Math.multiplyExact(n, n));
  }
}
