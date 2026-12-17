package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013188 E.g.f.: log(cosh(x)+arctan(x))=x-3/3!*x^3+12/4!*x^4-7/5!*x^5-168/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013188 extends EgfSequence {

  /** Construct the sequence. */
  public A013188() {
    super(0, "log((cosh(x)+atan(x)))");
  }
}
