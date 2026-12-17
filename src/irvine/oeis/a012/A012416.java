package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012416 arctanh(arctan(x)*exp(x))=x+2/2!*x^2+3/3!*x^3+20/4!*x^4+173/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012416 extends EgfSequence {

  /** Construct the sequence. */
  public A012416() {
    super(0, "atanh((atan(x)*exp(x)))");
  }
}
