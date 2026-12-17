package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201354 Expansion of e.g.f. exp(x) / (4 - 3*exp(x)).
 *
 * E.g.f.: exp(x) / (4 - 3*exp(x))
 * @author Georg Fischer
 */
public class A201354 extends EgfSequence {

  /** Construct the sequence. */
  public A201354() {
    super(0, "exp(x)/(4-(3*exp(x)))");
  }
}
