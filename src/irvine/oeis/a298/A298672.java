package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298672 Number of ordered ways of writing n^3 as a sum of n positive cubes.
 * @author Gregory Morse
 */
public class A298672 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298672() {
    super(0, 3, 1, false, n -> n, n -> Math.multiplyExact(Math.multiplyExact(n, n), n));
  }
}
