package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215679 n-th derivative of sech(x)^sinh(x) at x=0.
 *
 * E.g.f.: sech(x)^sinh(x)
 * @author Georg Fischer
 */
public class A215679 extends EgfSequence {

  /** Construct the sequence. */
  public A215679() {
    super(0, "exp((log(sech(x))*sinh(x)))");
  }
}
