package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009831 Expansion of e.g.f. tanh(x)*exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009831 extends EgfSequence {

  /** Construct the sequence. */
  public A009831() {
    super(0, "exp(tanh(x))*tanh(x)");
  }
}
