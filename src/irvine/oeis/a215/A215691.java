package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215691 n-th derivative of (x^x)^(x^(x^x)) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^((x+1)^(x+1)+1))
 * @author Georg Fischer
 */
public class A215691 extends EgfSequence {

  /** Construct the sequence. */
  public A215691() {
    super(0, "exp((log((x+1))*exp((log((x+1))*(exp((log((x+1))*(x+1)))+1)))))");
  }
}
