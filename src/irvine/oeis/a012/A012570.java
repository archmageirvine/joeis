package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012570 sech(sinh(x)*cos(x))=1-1/2!*x^2+13/4!*x^4-277/6!*x^6+12185/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012570 extends EgfSequence {

  /** Construct the sequence. */
  public A012570() {
    super(0, 2, "sech((sinh(x)*cos(x)))");
  }
}
