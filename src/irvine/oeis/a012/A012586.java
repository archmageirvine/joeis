package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012586 arcsin(arcsinh(x)*exp(x))=x+2/2!*x^2+3/3!*x^3+12/4!*x^4+93/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012586 extends EgfSequence {

  /** Construct the sequence. */
  public A012586() {
    super(1, "asin((asinh(x)*exp(x)))");
  }
}
