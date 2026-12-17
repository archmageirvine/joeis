package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012685 cosh(tanh(x)*arctan(x))=1+12/4!*x^4-480/6!*x^6+28560/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012685 extends EgfSequence {

  /** Construct the sequence. */
  public A012685() {
    super(0, 2, "cosh((tanh(x)*atan(x)))");
  }
}
