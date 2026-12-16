package irvine.oeis.a398;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A398252 Decimal expansion of Sum_{k&gt;=1} H(k,3) / (k^2 * 2^k), where H(k,3) = A007408(k)/A007409(k) is the k-th harmonic number of order 3.
 * @author Gregory Morse
 */
public class A398252 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A398252() {
    super(0, 2, 0, 3);
  }
}
