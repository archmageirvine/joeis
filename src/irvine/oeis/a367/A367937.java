package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367937 Expansion of e.g.f. exp(4*(exp(x) - 1) + 3*x).
 * @author Georg Fischer
 */
public class A367937 extends EgfSequence {

  /** Construct the sequence. */
  public A367937() {
    super(0, "exp((((4*x^0)*(exp(x)-1))+(3*x)))");
  }
}
