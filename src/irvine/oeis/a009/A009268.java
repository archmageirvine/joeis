package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009268 Expansion of e.g.f. exp(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009268 extends EgfSequence {

  /** Construct the sequence. */
  public A009268() {
    super(0, "exp(tanh(x)*exp(x))");
  }
}
