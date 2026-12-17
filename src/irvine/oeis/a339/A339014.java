package irvine.oeis.a339;

import irvine.oeis.gf.EgfSequence;

/**
 * A339014 E.g.f.: exp(2 * (exp(x) - 1 - x - x^2 / 2)).
 *
 * E.g.f.: exp(2 * (exp(x) - 1 - x - x^2 / 2))
 * @author Georg Fischer
 */
public class A339014 extends EgfSequence {

  /** Construct the sequence. */
  public A339014() {
    super(0, "exp((2*(((exp(x)-1)-x)-((x^2)/2))))");
  }
}
