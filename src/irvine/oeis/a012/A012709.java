package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012709 exp(arctanh(x)*exp(x))=1+x+3/2!*x^2+12/3!*x^3+57/4!*x^4+340/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012709 extends EgfSequence {

  /** Construct the sequence. */
  public A012709() {
    super(0, "exp((atanh(x)*exp(x)))");
  }
}
