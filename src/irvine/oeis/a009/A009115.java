package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009115 Expansion of e.g.f. cos(x)/exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009115 extends EgfSequence {

  /** Construct the sequence. */
  public A009115() {
    super(0, "cos(x)/exp(tanh(x))");
  }
}
