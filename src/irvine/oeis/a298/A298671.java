package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298671 Number of ordered ways of writing n^3 as a sum of n nonnegative cubes.
 * @author Gregory Morse
 */
public class A298671 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298671() {
    super(0, 3, 0, false, n -> n, n -> Math.multiplyExact(Math.multiplyExact(n, n), n));
  }
}
