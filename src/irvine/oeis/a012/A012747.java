package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012747 cosh(arctanh(x)*cos(x))=1+1/2!*x^2-3/4!*x^4+45/6!*x^6+2457/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012747 extends EgfSequence {

  /** Construct the sequence. */
  public A012747() {
    super(0, 2, "cosh((atanh(x)*cos(x)))");
  }
}
