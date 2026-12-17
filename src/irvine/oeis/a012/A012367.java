package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012367 arcsin(tan(x)*sin(x))=2/2!*x^2+4/4!*x^4+182/6!*x^6+4744/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012367 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012367() {
    super(0, 2, 2, "asin((tan(x)*sin(x)))");
  }
}
