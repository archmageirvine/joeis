package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013079 E.g.f.: sec(arcsinh(x)+log(x+1)) = 1 + 4/2!*x^2 - 6/3!*x^3 + 91/4!*x^4 - 470/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A013079 extends EgfSequence {

  /** Construct the sequence. */
  public A013079() {
    super(0, "sec((asinh(x)+log(1+x)))");
  }
}
