package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215588 n-th derivative of cosh(x)^tanh(x) at x=0.
 *
 * E.g.f.: cosh(x)^tanh(x)
 * @author Georg Fischer
 */
public class A215588 extends EgfSequence {

  /** Construct the sequence. */
  public A215588() {
    super(0, "exp((log(cosh(x))*tanh(x)))");
  }
}
