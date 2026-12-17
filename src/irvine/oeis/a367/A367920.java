package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367920 Expansion of e.g.f. exp(4*(exp(x) - 1) - 2*x).
 * @author Georg Fischer
 */
public class A367920 extends EgfSequence {

  /** Construct the sequence. */
  public A367920() {
    super(0, "exp((((4*x^0)*(exp(x)-1))-(2*x)))");
  }
}
