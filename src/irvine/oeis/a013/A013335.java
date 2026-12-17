package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013335 Expansion of e.g.f. tanh(exp(x) - sec(x)).
 * @author Sean A. Irvine
 */
public class A013335 extends EgfSequence {

  /** Construct the sequence. */
  public A013335() {
    super(0, "tanh((exp(x)-sec(x)))");
  }
}
