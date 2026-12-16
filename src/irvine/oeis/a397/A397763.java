package irvine.oeis.a397;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A397763 Decimal expansion of Sum_{k&gt;=1} H(k)/(k^4*2^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A397763 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A397763() {
    super(0, 4, 0, 1);
  }
}
