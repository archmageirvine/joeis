package irvine.oeis.a334;

import irvine.oeis.gf.EgfSequence;

/**
 * A334565 E.g.f.: exp(-(x + x^2 + x^3 + x^4 + x^5)).
 *
 * E.g.f.: exp(-(x + x^2 + x^3 + x^4 + x^5))
 * @author Georg Fischer
 */
public class A334565 extends EgfSequence {

  /** Construct the sequence. */
  public A334565() {
    super(0, "exp((-((((x+(x^2))+(x^3))+(x^4))+(x^5))))");
  }
}
