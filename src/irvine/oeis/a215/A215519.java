package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215519 n-th derivative of cosh(x)^sinh(x) at x=0.
 *
 * E.g.f.: cosh(x)^sinh(x)
 * @author Georg Fischer
 */
public class A215519 extends EgfSequence {

  /** Construct the sequence. */
  public A215519() {
    super(0, "exp((log(cosh(x))*sinh(x)))");
  }
}
