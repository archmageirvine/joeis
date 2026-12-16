package irvine.oeis.a398;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A398254 Decimal expansion of Sum_{k&gt;=1} H(k) * H(k,2) / (k^2 * 2^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number, and H(k,2) = A007406(k)/A007407(k) is the k-th harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398254 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A398254() {
    super(0, 2, 0, 1, 2);
  }
}
