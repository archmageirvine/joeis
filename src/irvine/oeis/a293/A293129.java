package irvine.oeis.a293;

import irvine.oeis.gf.OddPowerLogarithm;

/**
 * A293129 L.g.f.: Sum_{n=-oo..+oo} (x - x^(2*n-1))^(2*n-1) / (2*n-1).
 * @author Gregory Morse
 */
public class A293129 extends OddPowerLogarithm {

  /** Construct the sequence. */
  public A293129() {
    super(true, true);
  }
}
