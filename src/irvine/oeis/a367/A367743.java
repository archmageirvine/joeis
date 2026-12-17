package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367743 Expansion of e.g.f. exp(1 - x - exp(2*x)).
 * @author Georg Fischer
 */
public class A367743 extends EgfSequence {

  /** Construct the sequence. */
  public A367743() {
    super(0, "exp(((1-x)-exp((2*x))))");
  }
}
