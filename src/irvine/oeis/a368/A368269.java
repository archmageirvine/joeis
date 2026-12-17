package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368269 Expansion of e.g.f. exp(-2*x) / (1 - 2*x*exp(x)).
 * @author Georg Fischer
 */
public class A368269 extends EgfSequence {

  /** Construct the sequence. */
  public A368269() {
    super(0, "exp((0-(2*x)))/(1-((2*x)*exp(x)))");
  }
}
