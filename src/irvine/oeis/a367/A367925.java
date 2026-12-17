package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367925 Expansion of e.g.f. 1/(4 - x - 3*exp(x)).
 * @author Georg Fischer
 */
public class A367925 extends EgfSequence {

  /** Construct the sequence. */
  public A367925() {
    super(0, "1/(((4*x^0)-x)-((3*x^0)*exp(x)))");
  }
}
