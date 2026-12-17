package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012596 exp(arcsinh(x)*sin(x))=1+2/2!*x^2+4/4!*x^4-40/6!*x^6-688/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012596 extends EgfSequence {

  /** Construct the sequence. */
  public A012596() {
    super(0, 2, "exp((asinh(x)*sin(x)))");
  }
}
