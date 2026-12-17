package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292889 Expansion of e.g.f. exp(x^3 * exp(x)).
 *
 * E.g.f.: exp(x^3 * exp(x))
 * @author Georg Fischer
 */
public class A292889 extends EgfSequence {

  /** Construct the sequence. */
  public A292889() {
    super(0, "exp(((x^3)*exp(x)))");
  }
}
