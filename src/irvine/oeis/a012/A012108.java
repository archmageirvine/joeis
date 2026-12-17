package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012108 cosh(arcsin(sinh(x)))=1+1/2!*x^2+9/4!*x^4+201/6!*x^6+9649/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012108 extends EgfSequence {

  /** Construct the sequence. */
  public A012108() {
    super(0, 2, "cosh(asin(sinh(x)))");
  }
}
