package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368268 Expansion of e.g.f. exp(-x) / (1 - 2*x*exp(x)).
 * @author Georg Fischer
 */
public class A368268 extends EgfSequence {

  /** Construct the sequence. */
  public A368268() {
    super(0, "exp((0-x))/(1-((2*x)*exp(x)))");
  }
}
