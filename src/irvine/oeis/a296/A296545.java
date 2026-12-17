package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296545 Expansion of e.g.f. arcsinh(exp(x)-1).
 *
 * E.g.f.: arcsinh(exp(x)-1)
 * @author Georg Fischer
 */
public class A296545 extends EgfSequence {

  /** Construct the sequence. */
  public A296545() {
    super(0, "asinh((exp(x)-1))");
  }
}
