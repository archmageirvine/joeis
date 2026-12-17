package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346740 Expansion of e.g.f.: exp(exp(x) - 5*x - 1).
 * @author Georg Fischer
 */
public class A346740 extends EgfSequence {

  /** Construct the sequence. */
  public A346740() {
    super(0, "exp(exp(x)-5*x-1)");
  }
}
