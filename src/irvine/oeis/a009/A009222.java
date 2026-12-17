package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009222 Expansion of e.g.f.: exp(sinh(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009222 extends EgfSequence {

  /** Construct the sequence. */
  public A009222() {
    super(0, "exp(sinh(tanh(x)))");
  }
}
