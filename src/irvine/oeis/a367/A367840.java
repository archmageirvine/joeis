package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367840 Expansion of e.g.f. 1/(2 + x - exp(4*x)).
 * @author Georg Fischer
 */
public class A367840 extends EgfSequence {

  /** Construct the sequence. */
  public A367840() {
    super(0, "1/(((2*x^0)+x)-exp((4*x)))");
  }
}
