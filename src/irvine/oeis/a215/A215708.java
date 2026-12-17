package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215708 n-th derivative of (x^(x^x))^(x^x) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^(2*x+2))
 * @author Georg Fischer
 */
public class A215708 extends EgfSequence {

  /** Construct the sequence. */
  public A215708() {
    super(0, "exp((log((x+1))*exp((log((x+1))*((2*x)+2)))))");
  }
}
