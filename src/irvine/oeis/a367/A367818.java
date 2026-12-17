package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367818 Expansion of e.g.f. exp(1 - 3*x - exp(x)).
 * @author Georg Fischer
 */
public class A367818 extends EgfSequence {

  /** Construct the sequence. */
  public A367818() {
    super(0, "exp(((1-(3*x))-exp(x)))");
  }
}
