package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215709 n-th derivative of (x^x)^((x^x)^x) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^(x^2+2*x+2))
 * @author Georg Fischer
 */
public class A215709 extends EgfSequence {

  /** Construct the sequence. */
  public A215709() {
    super(0, "exp((log((x+1))*exp((log((x+1))*(((x^2)+(2*x))+2)))))");
  }
}
