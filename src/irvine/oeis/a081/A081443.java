package irvine.oeis.a081;

import irvine.oeis.gf.EgfSequence;

/**
 * A081443 Binomial transform of expansion of cosh(sinh(x)).
 *
 * E.g.f.: exp(x)*cosh(sinh(x))
 * @author Georg Fischer
 */
public class A081443 extends EgfSequence {

  /** Construct the sequence. */
  public A081443() {
    super(0, "exp(x)*cosh(sinh(x))");
  }
}
