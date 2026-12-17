package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012388 arcsin(tan(x)*tan(x))=2/2!*x^2+16/4!*x^4+392/6!*x^6+21376/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012388 extends EgfSequence {

  /** Construct the sequence. */
  public A012388() {
    super(0, 2, "asin((tan(x)^2))");
  }
}
