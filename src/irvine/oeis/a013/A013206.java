package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013206 E.g.f.: log(sech(x)+sinh(x))=x-2/2!*x^2+6/3!*x^3-20/4!*x^4+120/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013206 extends EgfSequence {

  /** Construct the sequence. */
  public A013206() {
    super(0, "log((sech(x)+sinh(x)))");
  }
}
