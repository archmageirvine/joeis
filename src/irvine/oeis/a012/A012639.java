package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012639 cos(arcsinh(x)*cos(x))=1-1/2!*x^2+17/4!*x^4-385/6!*x^6+15073/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012639 extends EgfSequence {

  /** Construct the sequence. */
  public A012639() {
    super(0, 2, "cos((asinh(x)*cos(x)))");
  }
}
