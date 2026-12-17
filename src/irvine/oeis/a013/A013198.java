package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013198 E.g.f.: log(sec(x)+arcsinh(x)) = x-2/3!*x^3+12/4!*x^4-32/5!*x^5+72/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013198 extends EgfSequence {

  /** Construct the sequence. */
  public A013198() {
    super(0, "log((sec(x)+asinh(x)))");
  }
}
