package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009259 Expansion of e.g.f.: exp(tanh(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009259 extends EgfSequence {

  /** Construct the sequence. */
  public A009259() {
    super(0, "exp(tanh(sinh(x)))");
  }
}
