package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346208 Expansion of e.g.f.: exp(-3*x) / (2 - exp(x)).
 *
 * E.g.f.: exp(-3*x) / (2 - exp(x))
 * @author Georg Fischer
 */
public class A346208 extends EgfSequence {

  /** Construct the sequence. */
  public A346208() {
    super(0, "exp((-(3*x)))/(2-exp(x))");
  }
}
