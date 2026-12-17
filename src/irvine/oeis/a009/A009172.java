package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009172 Expansion of e.g.f.: cosh(tanh(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009172 extends EgfSequence {

  /** Construct the sequence. */
  public A009172() {
    super(0, "cosh((tanh(x)*log(1+x)))");
  }
}
