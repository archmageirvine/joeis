package irvine.oeis.a293;

import irvine.oeis.gf.EgfSequence;

/**
 * A293016 E.g.f.: exp(-x^2 * exp(x)).
 *
 * E.g.f.: exp(-x^2 * exp(x))
 * @author Georg Fischer
 */
public class A293016 extends EgfSequence {

  /** Construct the sequence. */
  public A293016() {
    super(0, "exp((-((x^2)*exp(x))))");
  }
}
