package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009528 Expansion of e.g.f.: sin(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009528 extends EgfSequence {

  /** Construct the sequence. */
  public A009528() {
    super(0, "sin(tanh(x)*exp(x))");
  }
}
