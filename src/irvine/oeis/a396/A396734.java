package irvine.oeis.a396;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A396734 Decimal expansion of Sum_{k&gt;=1} H(k)/(k^3*2^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A396734 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A396734() {
    super(0, 3, 0, 1);
  }
}
