package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298937 Number of ordered ways of writing n^2 as a sum of n positive cubes.
 * @author Gregory Morse
 */
public class A298937 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298937() {
    super(0, 3, 1, false, n -> n, n -> Math.multiplyExact(n, n));
  }
}
