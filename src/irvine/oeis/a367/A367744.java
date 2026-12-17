package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367744 Expansion of e.g.f. exp(1 - x - exp(3*x)).
 * @author Georg Fischer
 */
public class A367744 extends EgfSequence {

  /** Construct the sequence. */
  public A367744() {
    super(0, "exp(((1-x)-exp((3*x))))");
  }
}
