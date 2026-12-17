package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367924 Expansion of e.g.f. 1/(3 - x - 2*exp(x)).
 * @author Georg Fischer
 */
public class A367924 extends EgfSequence {

  /** Construct the sequence. */
  public A367924() {
    super(0, "1/(((3*x^0)-x)-((2*x^0)*exp(x)))");
  }
}
