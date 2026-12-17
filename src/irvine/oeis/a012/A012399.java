package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012399 arctan(arctan(x)*log(x+1))=2/2!*x^2-3/3!*x^3-10/5!*x^5-32/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012399 extends EgfSequence {

  /** Construct the sequence. */
  public A012399() {
    super(0, "atan((atan(x)*log(1+x)))");
  }
}
