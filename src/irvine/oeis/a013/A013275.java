package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013275 E.g.f. sinh(log(x+1) - arcsinh(x)) = -1/2!*x^2 + 3/3!*x^3 - 6/4!*x^4 + 15/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A013275 extends EgfSequence {

  /** Construct the sequence. */
  public A013275() {
    super(0, "sinh((log(1+x)-asinh(x)))");
  }
}
