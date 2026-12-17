package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215710 n-th derivative of x^(((x^x)^x)^x) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^((x+1)^3))
 * @author Georg Fischer
 */
public class A215710 extends EgfSequence {

  /** Construct the sequence. */
  public A215710() {
    super(0, "exp((log((x+1))*exp((log((x+1))*((x+1)^3)))))");
  }
}
