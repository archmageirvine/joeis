package irvine.oeis.a179;

import irvine.oeis.gf.EgfSequence;

/**
 * A179230 n-th derivative of x^(x^x) at x=1.
 *
 * E.g.f.: (x+1)^((x+1)^(x+1))
 * @author Georg Fischer
 */
public class A179230 extends EgfSequence {

  /** Construct the sequence. */
  public A179230() {
    super(0, "exp((log((x+1))*exp((log((x+1))*(x+1)))))");
  }
}
