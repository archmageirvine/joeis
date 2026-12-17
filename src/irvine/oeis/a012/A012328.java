package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012328 exp(arcsin(x)*sin(x))=1+2/2!*x^2+12/4!*x^4+160/6!*x^6+5264/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012328 extends EgfSequence {

  /** Construct the sequence. */
  public A012328() {
    super(0, 2, "exp((asin(x)*sin(x)))");
  }
}
