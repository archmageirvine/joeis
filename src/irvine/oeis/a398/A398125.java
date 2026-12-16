package irvine.oeis.a398;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A398125 Decimal expansion of Sum_{k&gt;=1} H(k,2) / (k^2 * 2^k), where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398125 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A398125() {
    super(0, 2, 0, 2);
  }
}
