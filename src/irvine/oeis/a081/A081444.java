package irvine.oeis.a081;

import irvine.oeis.gf.EgfSequence;

/**
 * A081444 Second binomial transform of expansion of cosh(sinh(x)).
 *
 * E.g.f.: exp(2*x)*cosh(sinh(x))
 * @author Georg Fischer
 */
public class A081444 extends EgfSequence {

  /** Construct the sequence. */
  public A081444() {
    super(0, "exp((2*x))*cosh(sinh(x))");
  }
}
