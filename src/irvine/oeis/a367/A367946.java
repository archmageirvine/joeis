package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367946 Expansion of e.g.f. exp(2*(exp(2*x) - 1) + x).
 * @author Georg Fischer
 */
public class A367946 extends EgfSequence {

  /** Construct the sequence. */
  public A367946() {
    super(0, "exp((((2*x^0)*(exp((2*x))-1))+x))");
  }
}
