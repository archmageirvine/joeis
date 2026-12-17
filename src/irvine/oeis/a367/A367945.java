package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367945 Expansion of e.g.f. exp(2*(exp(2*x) - 1) - x).
 * @author Georg Fischer
 */
public class A367945 extends EgfSequence {

  /** Construct the sequence. */
  public A367945() {
    super(0, "exp((((2*x^0)*(exp((2*x))-1))-x))");
  }
}
