package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009623 Expansion of e.g.f. sinh(x)*exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009623 extends EgfSequence {

  /** Construct the sequence. */
  public A009623() {
    super(0, "exp(sinh(x))*sinh(x)");
  }
}
