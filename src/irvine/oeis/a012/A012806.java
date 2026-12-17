package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012806 cos(sec(x)*arctan(x))=1-1/2!*x^2-3/4!*x^4-165/6!*x^6+1337/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012806 extends EgfSequence {

  /** Construct the sequence. */
  public A012806() {
    super(0, 2, "cos((sec(x)*atan(x)))");
  }
}
