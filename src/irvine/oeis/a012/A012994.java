package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012994 cosh(arctan(x)+arcsin(x))=1+4/2!*x^2+8/4!*x^4+310/6!*x^6+4600/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012994 extends EgfSequence {

  /** Construct the sequence. */
  public A012994() {
    super(0, 2, "cosh((atan(x)+asin(x)))");
  }
}
