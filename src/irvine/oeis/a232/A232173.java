package irvine.oeis.a232;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A232173 Number of ways of writing n^2 as a sum of n squares.
 * @author Gregory Morse
 */
public class A232173 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A232173() {
    super(0, 2, 0, true, n -> n, n -> Math.multiplyExact(n, n));
  }
}
