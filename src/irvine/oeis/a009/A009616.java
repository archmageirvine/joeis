package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009616 Expansion of e.g.f.: sinh(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009616 extends EgfSequence {

  /** Construct the sequence. */
  public A009616() {
    super(0, "sinh(tanh(x)*exp(x))");
  }
}
