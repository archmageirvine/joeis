package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013024 sech(sinh(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+53/4!*x^4-310/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013024 extends EgfSequence {

  /** Construct the sequence. */
  public A013024() {
    super(0, "sech((sinh(x)+log(1+x)))");
  }
}
