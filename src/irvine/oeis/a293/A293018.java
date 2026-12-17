package irvine.oeis.a293;

import irvine.oeis.gf.EgfSequence;

/**
 * A293018 E.g.f.: exp(-x^4 * exp(x)).
 *
 * E.g.f.: exp(-x^4 * exp(x))
 * @author Georg Fischer
 */
public class A293018 extends EgfSequence {

  /** Construct the sequence. */
  public A293018() {
    super(0, "exp((-((x^4)*exp(x))))");
  }
}
