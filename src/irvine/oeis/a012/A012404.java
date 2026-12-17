package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012404 arctanh(arctan(x)*log(x+1))=2/2!*x^2-3/3!*x^3-10/5!*x^5+448/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012404 extends EgfSequence {

  /** Construct the sequence. */
  public A012404() {
    super(0, "atanh((atan(x)*log(1+x)))");
  }
}
