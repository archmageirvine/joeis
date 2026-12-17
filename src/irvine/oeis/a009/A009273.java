package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009273 Expansion of e.g.f. exp(x*tanh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009273 extends EgfSequence {

  /** Construct the sequence. */
  public A009273() {
    super(0, 2, "exp(x*tanh(x))");
  }
}
