package irvine.oeis.a396;

import irvine.oeis.cons.DyadicHarmonicSum;

/**
 * A396735 Decimal expansion of Sum_{k&gt;=1} H(k)/((k+1)^4*2^k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A396735 extends DyadicHarmonicSum {

  /** Construct the sequence. */
  public A396735() {
    super(0, 4, 1, 1);
  }
}
