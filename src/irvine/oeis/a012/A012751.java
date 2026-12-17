package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012751 tan(arctanh(x)*sinh(x))=2/2!*x^2+12/4!*x^4+430/6!*x^6+27384/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012751 extends EgfSequence {

  /** Construct the sequence. */
  public A012751() {
    super(0, 2, "tan((atanh(x)*sinh(x)))");
  }
}
