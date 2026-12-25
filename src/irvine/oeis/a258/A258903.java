package irvine.oeis.a258;

import irvine.oeis.gf.DilatedExponentialMoments;

/**
 * A258903 E.g.f.: 2 - exp(2) + Sum_{n&gt;=1} 2^n * exp(3*x^n) / n!.
 * @author Gregory Morse
 */
public class A258903 extends DilatedExponentialMoments {

  /** Construct the sequence. */
  public A258903() {
    super(3);
  }
}
