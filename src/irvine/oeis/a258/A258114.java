package irvine.oeis.a258;

import irvine.oeis.gf.EgfSequence;

/**
 * A258114 E.g.f.: Sum_{n&gt;=0} x^n * cosh(n*x).
 *
 * E.g.f.: (1 - x*cosh(x)) / (1 - 2*x*cosh(x) + x^2)
 * @author Georg Fischer
 */
public class A258114 extends EgfSequence {

  /** Construct the sequence. */
  public A258114() {
    super(0, "(1-(x*cosh(x)))/((1-((2*x)*cosh(x)))+(x^2))");
  }
}
