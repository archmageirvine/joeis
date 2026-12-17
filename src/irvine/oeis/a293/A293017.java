package irvine.oeis.a293;

import irvine.oeis.gf.EgfSequence;

/**
 * A293017 E.g.f.: exp(-x^3 * exp(x)).
 *
 * E.g.f.: exp(-x^3 * exp(x))
 * @author Georg Fischer
 */
public class A293017 extends EgfSequence {

  /** Construct the sequence. */
  public A293017() {
    super(0, "exp((-((x^3)*exp(x))))");
  }
}
