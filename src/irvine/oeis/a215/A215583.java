package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215583 n-th derivative of cosh(x)^sin(x) at x=0.
 *
 * E.g.f.: cosh(x)^sin(x)
 * @author Georg Fischer
 */
public class A215583 extends EgfSequence {

  /** Construct the sequence. */
  public A215583() {
    super(0, "exp((log(cosh(x))*sin(x)))");
  }
}
