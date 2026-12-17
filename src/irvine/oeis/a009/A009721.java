package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009721 Expansion of e.g.f.: tan(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009721 extends EgfSequence {

  /** Construct the sequence. */
  public A009721() {
    super(0, "tan(tanh(x)*exp(x))");
  }
}
