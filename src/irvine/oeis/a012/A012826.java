package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012826 cos(sec(x)*arcsinh(x))=1-1/2!*x^2-7/4!*x^4-145/6!*x^6-2063/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012826 extends EgfSequence {

  /** Construct the sequence. */
  public A012826() {
    super(0, 2, "cos((sec(x)*asinh(x)))");
  }
}
