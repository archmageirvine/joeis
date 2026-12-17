package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012423 arctan(arctan(x)*sin(x))=2/2!*x^2-12/4!*x^4-50/6!*x^6+12936/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012423 extends EgfSequence {

  /** Construct the sequence. */
  public A012423() {
    super(0, 2, "atan((atan(x)*sin(x)))");
  }
}
