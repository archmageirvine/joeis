package irvine.oeis.a293;

import irvine.oeis.gf.OddPowerLogarithm;

/**
 * A293598 L.g.f.: Sum_{n&gt;=1} x^((2*n-1)^2) / ( (2*n-1) * (1 - x^(2*n))^(2*n-1) ).
 * @author Gregory Morse
 */
public class A293598 extends OddPowerLogarithm {

  /** Construct the sequence. */
  public A293598() {
    super(false, true);
  }
}
