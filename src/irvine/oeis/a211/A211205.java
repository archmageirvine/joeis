package irvine.oeis.a211;

import irvine.oeis.gf.EgfSequence;

/**
 * A211205 n-th derivative of x^(x^(x^(x^(x^x)))) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^((x+1)^((x+1)^((x+1)^(x+1)))))
 * @author Georg Fischer
 */
public class A211205 extends EgfSequence {

  /** Construct the sequence. */
  public A211205() {
    super(0, "exp((log((x+1))*exp((log((x+1))*exp((log((x+1))*exp((log((x+1))*exp((log((x+1))*(x+1)))))))))))");
  }
}
