package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013091 E.g.f.: exp(arcsinh(x)+tan(x)) = 1 + 2*x + 4/2!*x^2 + 9/3!*x^3 + 24/4!*x^4 + 97/5!*x^5 + ....
 * @author Sean A. Irvine
 */
public class A013091 extends EgfSequence {

  /** Construct the sequence. */
  public A013091() {
    super(0, "exp((asinh(x)+tan(x)))");
  }
}
