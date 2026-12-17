package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013055 sech(sinh(x)+tan(x))=1-4/2!*x^2+56/4!*x^4-1798/6!*x^6+107880/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013055 extends EgfSequence {

  /** Construct the sequence. */
  public A013055() {
    super(0, 2, "sech((sinh(x)+tan(x)))");
  }
}
