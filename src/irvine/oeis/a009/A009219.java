package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009219 Expansion of e.g.f.: exp(sinh(sin(x))).
 * @author Sean A. Irvine
 */
public class A009219 extends EgfSequence {

  /** Construct the sequence. */
  public A009219() {
    super(0, "exp(sinh(sin(x)))");
  }
}
