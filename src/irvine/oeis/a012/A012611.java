package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012611 sin(arcsinh(x)*tan(x))=2/2!*x^2+4/4!*x^4-10/6!*x^6-2872/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012611 extends EgfSequence {

  /** Construct the sequence. */
  public A012611() {
    super(0, 2, "sin((asinh(x)*tan(x)))");
  }
}
