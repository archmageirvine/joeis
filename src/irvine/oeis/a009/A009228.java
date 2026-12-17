package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009228 Expansion of e.g.f.: exp(sinh(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009228 extends EgfSequence {

  /** Construct the sequence. */
  public A009228() {
    super(0, "exp((sinh(x)*cos(x)))");
  }
}
