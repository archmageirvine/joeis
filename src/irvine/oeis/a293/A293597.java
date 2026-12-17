package irvine.oeis.a293;

import irvine.oeis.gf.OddPowerLogarithm;

/**
 * A293597 L.g.f.: Sum_{n&gt;=1} (x - x^(2*n-1))^(2*n-1) / (2*n-1).
 * @author Gregory Morse
 */
public class A293597 extends OddPowerLogarithm {

  /** Construct the sequence. */
  public A293597() {
    super(true, false);
  }
}
