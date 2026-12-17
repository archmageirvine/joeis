package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009092 Expansion of e.g.f. cos(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009092 extends EgfSequence {

  /** Construct the sequence. */
  public A009092() {
    super(0, "cos(tanh(x)*exp(x))");
  }
}
