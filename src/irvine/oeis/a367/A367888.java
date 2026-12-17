package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367888 Expansion of e.g.f. exp(3*(exp(x) - 1) - 2*x).
 * @author Georg Fischer
 */
public class A367888 extends EgfSequence {

  /** Construct the sequence. */
  public A367888() {
    super(0, "exp((((3*x^0)*(exp(x)-1))-(2*x)))");
  }
}
