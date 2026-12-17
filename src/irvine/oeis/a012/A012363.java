package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012363 arctanh(tan(x)*exp(x))=x+2/2!*x^2+7/3!*x^3+36/4!*x^4+285/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012363 extends EgfSequence {

  /** Construct the sequence. */
  public A012363() {
    super(0, "atanh((tan(x)*exp(x)))");
  }
}
