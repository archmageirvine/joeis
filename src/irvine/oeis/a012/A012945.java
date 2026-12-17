package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012945 cosh(tan(x)+sin(x))=1+4/2!*x^2+24/4!*x^4+438/6!*x^6+16072/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012945 extends EgfSequence {

  /** Construct the sequence. */
  public A012945() {
    super(0, 2, "cosh((tan(x)+sin(x)))");
  }
}
