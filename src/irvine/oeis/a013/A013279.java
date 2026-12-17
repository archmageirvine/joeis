package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013279 cosh(log(x+1)-arcsinh(x))=1+3/4!*x^4-30/5!*x^5+180/6!*x^6-945/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013279 extends EgfSequence {

  /** Construct the sequence. */
  public A013279() {
    super(0, "cosh((log(1+x)-asinh(x)))");
  }
}
