package irvine.oeis.a330;

import irvine.oeis.gf.EgfSequence;

/**
 * A330041 Expansion of e.g.f. exp(cosh(exp(x) - 1) - 1).
 *
 * E.g.f.: exp(cosh(exp(x) - 1) - 1)
 * @author Georg Fischer
 */
public class A330041 extends EgfSequence {

  /** Construct the sequence. */
  public A330041() {
    super(0, "exp((cosh((exp(x)-1))-1))");
  }
}
