package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368267 Expansion of e.g.f. exp(2*x) / (1 - 2*x*exp(x)).
 * @author Georg Fischer
 */
public class A368267 extends EgfSequence {

  /** Construct the sequence. */
  public A368267() {
    super(0, "exp((2*x))/(1-((2*x)*exp(x)))");
  }
}
