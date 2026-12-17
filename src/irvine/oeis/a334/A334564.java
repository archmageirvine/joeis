package irvine.oeis.a334;

import irvine.oeis.gf.EgfSequence;

/**
 * A334564 E.g.f.: exp(-(x + x^2 + x^3 + x^4)).
 *
 * E.g.f.: exp(-(x + x^2 + x^3 + x^4))
 * @author Georg Fischer
 */
public class A334564 extends EgfSequence {

  /** Construct the sequence. */
  public A334564() {
    super(0, "exp((-(((x+(x^2))+(x^3))+(x^4))))");
  }
}
