package irvine.oeis.a330;

import irvine.oeis.gf.EgfSequence;

/**
 * A330047 Expansion of e.g.f. exp(-x) / (1 - sinh(x)).
 *
 * E.g.f.: exp(-x) / (1 - sinh(x))
 * @author Georg Fischer
 */
public class A330047 extends EgfSequence {

  /** Construct the sequence. */
  public A330047() {
    super(0, "exp((-x))/(1-sinh(x))");
  }
}
