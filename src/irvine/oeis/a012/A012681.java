package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012681 cos(tanh(x)*arctan(x))=1-12/4!*x^4+480/6!*x^6-25200/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012681 extends EgfSequence {

  /** Construct the sequence. */
  public A012681() {
    super(0, 2, "cos((tanh(x)*atan(x)))");
  }
}
