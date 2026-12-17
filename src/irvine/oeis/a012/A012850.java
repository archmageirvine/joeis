package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012850 cosh(sec(x)*arctanh(x))=1+1/2!*x^2+21/4!*x^4+765/6!*x^6+46473/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012850 extends EgfSequence {

  /** Construct the sequence. */
  public A012850() {
    super(0, 2, "cosh((sec(x)*atanh(x)))");
  }
}
