package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012749 sech(arctanh(x)*cos(x))=1-1/2!*x^2+9/4!*x^4-225/6!*x^6+6993/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012749 extends EgfSequence {

  /** Construct the sequence. */
  public A012749() {
    super(0, 2, "sech((atanh(x)*cos(x)))");
  }
}
