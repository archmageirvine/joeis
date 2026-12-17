package irvine.oeis.a367;

import irvine.oeis.gf.EgfSequence;

/**
 * A367876 Expansion of e.g.f. exp(x * (2 - exp(x))).
 * @author Georg Fischer
 */
public class A367876 extends EgfSequence {

  /** Construct the sequence. */
  public A367876() {
    super(0, "exp((x*((2*x^0)-exp(x))))");
  }
}
