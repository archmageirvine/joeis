package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367919 Expansion of e.g.f. exp(4*(exp(x) - 1) - x).
 * @author Georg Fischer
 */
public class A367919 extends EgfSequence {

  /** Construct the sequence. */
  public A367919() {
    super(0, "exp((((4*x^0)*(exp(x)-1))-x))");
  }
}
