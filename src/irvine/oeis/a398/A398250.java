package irvine.oeis.a398;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A398250 Decimal expansion of Sum_{k&gt;=1} H(k,2) / (k^3 * 2^k), where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398250 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A398250() {
    super(0, 3, 0, 2);
  }
}
