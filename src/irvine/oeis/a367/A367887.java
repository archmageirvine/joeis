package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367887 Expansion of e.g.f. exp(2*x) / (1 - 2*sinh(x)).
 * @author Georg Fischer
 */
public class A367887 extends EgfSequence {

  /** Construct the sequence. */
  public A367887() {
    super(0, "exp((2*x))/(1-((2*x^0)*sinh(x)))");
  }
}
