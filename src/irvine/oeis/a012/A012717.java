package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012717 arctanh(arctanh(x)*exp(x))=x+2/2!*x^2+7/3!*x^3+36/4!*x^4+293/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012717 extends EgfSequence {

  /** Construct the sequence. */
  public A012717() {
    super(0, "atanh((atanh(x)*exp(x)))");
  }
}
