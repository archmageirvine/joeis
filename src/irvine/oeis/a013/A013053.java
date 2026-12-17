package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013053 cosh(sinh(x)+tan(x))=1+4/2!*x^2+40/4!*x^4+838/6!*x^6+30552/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013053 extends EgfSequence {

  /** Construct the sequence. */
  public A013053() {
    super(0, 2, "cosh((sinh(x)+tan(x)))");
  }
}
