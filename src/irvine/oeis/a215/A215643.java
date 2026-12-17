package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215643 n-th derivative of x^((x^(x^x))^x) at x=1.
 *
 * E.g.f.: (x+1)^(((x+1)^((x+1)^(x+1)))^(x+1))
 * @author Georg Fischer
 */
public class A215643 extends EgfSequence {

  /** Construct the sequence. */
  public A215643() {
    super(0, "exp((log((x+1))*exp((log(exp((log((x+1))*exp((log((x+1))*(x+1))))))*(x+1)))))");
  }
}
