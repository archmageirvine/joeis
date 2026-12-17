package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012450 arcsinh(arctan(x)*tan(x))=2/2!*x^2+40/6!*x^6-2688/8!*x^8+210208/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012450 extends EgfSequence {

  /** Construct the sequence. */
  public A012450() {
    super(1, 2, "asinh((atan(x)*tan(x)))");
  }
}
