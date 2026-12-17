package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012645 sech(arcsinh(x)*cos(x))=1-1/2!*x^2+21/4!*x^4-765/6!*x^6+53193/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012645 extends EgfSequence {

  /** Construct the sequence. */
  public A012645() {
    super(0, 2, "sech((asinh(x)*cos(x)))");
  }
}
