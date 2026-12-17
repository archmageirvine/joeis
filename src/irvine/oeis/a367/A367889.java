package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367889 Expansion of e.g.f. exp(3*(exp(x) - 1) + 2*x).
 * @author Georg Fischer
 */
public class A367889 extends EgfSequence {

  /** Construct the sequence. */
  public A367889() {
    super(0, "exp((((3*x^0)*(exp(x)-1))+(2*x)))");
  }
}
