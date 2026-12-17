package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012592 arctanh(arcsinh(x)*exp(x))=x+2/2!*x^2+4/3!*x^3+24/4!*x^4+188/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012592 extends EgfSequence {

  /** Construct the sequence. */
  public A012592() {
    super(0, "atanh((asinh(x)*exp(x)))");
  }
}
