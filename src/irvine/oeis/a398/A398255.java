package irvine.oeis.a398;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A398255 Decimal expansion of Sum_{k&gt;=1} H(k)^3 / (k^2 * 2^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A398255 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A398255() {
    super(0, 2, 0, 1, 1, 1);
  }
}
