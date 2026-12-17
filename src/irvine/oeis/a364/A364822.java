package irvine.oeis.a364;

import irvine.oeis.gf.EgfSequence;

/**
 * A364822 Expansion of e.g.f. cosh(x) / (1 - 2*sinh(x)).
 * @author Georg Fischer
 */
public class A364822 extends EgfSequence {

  /** Construct the sequence. */
  public A364822() {
    super(0, "cosh(x)/(1-((2*x^0)*sinh(x)))");
  }
}
