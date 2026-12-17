package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009239 Expansion of e.g.f.: exp(tan(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009239 extends EgfSequence {

  /** Construct the sequence. */
  public A009239() {
    super(0, "exp(tan(sinh(x)))");
  }
}
