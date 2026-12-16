package irvine.oeis.a398;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A398128 Decimal expansion of Sum_{k&gt;=1} H(k,4) / (k * 2^k), where H(k,4) = A007410(k)/A007480(k) is the k-th generalized harmonic number of order 4.
 * @author Gregory Morse
 */
public class A398128 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A398128() {
    super(0, 1, 0, 4);
  }
}
