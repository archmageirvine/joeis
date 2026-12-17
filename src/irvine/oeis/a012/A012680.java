package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012680 arctan(tanh(x)*arctan(x))=2/2!*x^2-16/4!*x^4+80/6!*x^6+14464/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012680 extends EgfSequence {

  /** Construct the sequence. */
  public A012680() {
    super(0, 2, "atan((tanh(x)*atan(x)))");
  }
}
