package irvine.oeis.a179;

import irvine.oeis.gf.EgfSequence;

/**
 * A179505 n-th derivative of x^(x^(x^(x^x))) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^((x+1)^((x+1)^(x+1))))
 * @author Georg Fischer
 */
public class A179505 extends EgfSequence {

  /** Construct the sequence. */
  public A179505() {
    super(0, "exp((log((x+1))*exp((log((x+1))*exp((log((x+1))*exp((log((x+1))*(x+1)))))))))");
  }
}
