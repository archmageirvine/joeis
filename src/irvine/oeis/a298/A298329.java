package irvine.oeis.a298;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A298329 Number of ordered ways of writing n^2 as a sum of n squares of nonnegative integers.
 * @author Gregory Morse
 */
public class A298329 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A298329() {
    super(0, 2, 0, false, n -> n, n -> Math.multiplyExact(n, n));
  }
}
