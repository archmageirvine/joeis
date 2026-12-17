package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012485 cos(cos(x)*arcsin(x))=1-1/2!*x^2+9/4!*x^4-105/6!*x^6+1393/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012485 extends EgfSequence {

  /** Construct the sequence. */
  public A012485() {
    super(0, 2, "cos((cos(x)*asin(x)))");
  }
}
