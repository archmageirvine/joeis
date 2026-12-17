package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009829 Expansion of e.g.f.: tanh(x)*exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009829 extends EgfSequence {

  /** Construct the sequence. */
  public A009829() {
    super(0, "exp(sinh(x))*tanh(x)");
  }
}
