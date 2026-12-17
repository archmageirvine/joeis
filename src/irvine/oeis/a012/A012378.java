package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012378 tan(tan(x)*arcsin(x))=2/2!*x^2+12/4!*x^4+430/6!*x^6+26040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012378 extends EgfSequence {

  /** Construct the sequence. */
  public A012378() {
    super(0, 2, "tan((tan(x)*asin(x)))");
  }
}
