package irvine.oeis.a344;

import irvine.oeis.gf.EgfSequence;

/**
 * A344037 Expansion of e.g.f.: exp(-2*x) / (2 - exp(x)).
 *
 * E.g.f.: exp(-2*x) / (2 - exp(x))
 * @author Georg Fischer
 */
public class A344037 extends EgfSequence {

  /** Construct the sequence. */
  public A344037() {
    super(0, "exp((-(2*x)))/(2-exp(x))");
  }
}
