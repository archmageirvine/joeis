package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012952 cos(tan(x)+arcsin(x))=1-4/2!*x^2-8/4!*x^4+26/6!*x^6+4008/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012952 extends EgfSequence {

  /** Construct the sequence. */
  public A012952() {
    super(0, 2, "cos((tan(x)+asin(x)))");
  }
}
