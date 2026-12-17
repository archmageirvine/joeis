package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012506 cosh(cos(x)*arctan(x))=1+1/2!*x^2-19/4!*x^4+445/6!*x^6-14663/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012506 extends EgfSequence {

  /** Construct the sequence. */
  public A012506() {
    super(0, 2, "cosh((cos(x)*atan(x)))");
  }
}
