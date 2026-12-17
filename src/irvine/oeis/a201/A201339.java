package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201339 Expansion of e.g.f. exp(x) / (3 - 2*exp(x)).
 *
 * E.g.f.: exp(x) / (3 - 2*exp(x))
 * @author Georg Fischer
 */
public class A201339 extends EgfSequence {

  /** Construct the sequence. */
  public A201339() {
    super(0, "exp(x)/(3-(2*exp(x)))");
  }
}
