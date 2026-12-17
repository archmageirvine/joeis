package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292970 Expansion of e.g.f. exp(x^5 * exp(-x)).
 *
 * E.g.f.: exp(x^5 * exp(-x))
 * @author Georg Fischer
 */
public class A292970 extends EgfSequence {

  /** Construct the sequence. */
  public A292970() {
    super(0, "exp(((x^5)*exp((-x))))");
  }
}
