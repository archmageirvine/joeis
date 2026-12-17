package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012648 exp(arcsinh(x)*arcsinh(x))=1+2/2!*x^2+4/4!*x^4+8/6!*x^6-240/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012648 extends EgfSequence {

  /** Construct the sequence. */
  public A012648() {
    super(0, 2, "exp((asinh(x)^2))");
  }
}
