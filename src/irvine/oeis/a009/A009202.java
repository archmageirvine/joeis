package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009202 Expansion of e.g.f.: exp(sin(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009202 extends EgfSequence {

  /** Construct the sequence. */
  public A009202() {
    super(0, "exp(sin(sinh(x)))");
  }
}
