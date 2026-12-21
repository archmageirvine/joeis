package irvine.oeis.a319;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A319223 Number of ordered ways of writing n^3 as a sum of n squares.
 * @author Gregory Morse
 */
public class A319223 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A319223() {
    super(0, 2, 0, true, n -> n, n -> Math.multiplyExact(Math.multiplyExact(n, n), n));
  }
}
