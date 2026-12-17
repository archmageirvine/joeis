package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012616 arcsinh(arcsinh(x)*tan(x))=2/2!*x^2+4/4!*x^4-10/6!*x^6-2872/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012616 extends EgfSequence {

  /** Construct the sequence. */
  public A012616() {
    super(0, 2, "asinh((asinh(x)*tan(x)))");
  }
}
