package irvine.oeis.a316;

import irvine.oeis.gf.EgfSequence;

/**
 * A316158 Expansion of e.g.f. exp(exp(exp(x*exp(x)) - 1) - 1).
 *
 * E.g.f.: exp(exp(exp(x*exp(x)) - 1) - 1)
 * @author Georg Fischer
 */
public class A316158 extends EgfSequence {

  /** Construct the sequence. */
  public A316158() {
    super(0, "exp((exp((exp((x*exp(x)))-1))-1))");
  }
}
