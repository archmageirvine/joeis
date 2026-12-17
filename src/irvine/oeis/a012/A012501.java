package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012501 cos(cos(x)*arctan(x))=1-1/2!*x^2+21/4!*x^4-645/6!*x^6+34153/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012501 extends EgfSequence {

  /** Construct the sequence. */
  public A012501() {
    super(0, 2, "cos((cos(x)*atan(x)))");
  }
}
