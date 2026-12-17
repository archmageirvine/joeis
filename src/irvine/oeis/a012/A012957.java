package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012957 cosh(tan(x)+arcsin(x))=1+4/2!*x^2+40/4!*x^4+934/6!*x^6+39064/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012957 extends EgfSequence {

  /** Construct the sequence. */
  public A012957() {
    super(0, 2, "cosh((tan(x)+asin(x)))");
  }
}
