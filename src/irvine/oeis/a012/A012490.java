package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012490 cosh(cos(x)*arcsin(x))=1+1/2!*x^2-7/4!*x^4+25/6!*x^6+1297/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012490 extends EgfSequence {

  /** Construct the sequence. */
  public A012490() {
    super(0, 2, "cosh((cos(x)*asin(x)))");
  }
}
