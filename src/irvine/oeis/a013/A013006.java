package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013006 cosh(arctan(x)+tan(x))=1+4/2!*x^2+16/4!*x^4+544/6!*x^6+11008/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013006 extends EgfSequence {

  /** Construct the sequence. */
  public A013006() {
    super(0, 2, "cosh((atan(x)+tan(x)))");
  }
}
