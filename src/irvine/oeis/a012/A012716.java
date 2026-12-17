package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012716 arcsinh(arctanh(x)*exp(x))=x+2/2!*x^2+4/3!*x^3-52/5!*x^5-440/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012716 extends EgfSequence {

  /** Construct the sequence. */
  public A012716() {
    super(0, "asinh((atanh(x)*exp(x)))");
  }
}
