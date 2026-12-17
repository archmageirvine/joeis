package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012436 cos(arctan(x)*arcsin(x))=1-12/4!*x^4+120/6!*x^6-7728/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012436 extends EgfSequence {

  /** Construct the sequence. */
  public A012436() {
    super(0, 2, "cos((atan(x)*asin(x)))");
  }
}
