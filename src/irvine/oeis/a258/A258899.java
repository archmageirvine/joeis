package irvine.oeis.a258;

import irvine.oeis.gf.DilatedExponentialMoments;

/**
 * A258899 E.g.f.: 2 - exp(2) + Sum_{n&gt;=1} 2^n * exp(x^n) / n!.
 * @author Gregory Morse
 */
public class A258899 extends DilatedExponentialMoments {

  /** Construct the sequence. */
  public A258899() {
    super(1);
  }
}
