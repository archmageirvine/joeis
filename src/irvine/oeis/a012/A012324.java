package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012324 arctanh(arcsin(x)*exp(x))=x+2/2!*x^2+6/3!*x^3+32/4!*x^4+248/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012324 extends EgfSequence {

  /** Construct the sequence. */
  public A012324() {
    super(0, "atanh((asin(x)*exp(x)))");
  }
}
