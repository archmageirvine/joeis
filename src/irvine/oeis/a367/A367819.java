package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367819 Expansion of e.g.f. exp(1 - 4*x - exp(x)).
 * @author Georg Fischer
 */
public class A367819 extends EgfSequence {

  /** Construct the sequence. */
  public A367819() {
    super(0, "exp(((1-(4*x))-exp(x)))");
  }
}
