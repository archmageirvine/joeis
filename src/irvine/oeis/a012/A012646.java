package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012646 exp(arcsinh(x)*sinh(x))=1+2/2!*x^2+12/4!*x^4+160/6!*x^6+2576/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012646 extends EgfSequence {

  /** Construct the sequence. */
  public A012646() {
    super(0, 2, "exp((asinh(x)*sinh(x)))");
  }
}
