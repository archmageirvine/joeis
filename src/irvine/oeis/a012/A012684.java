package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012684 tanh(tanh(x)*arctan(x))=2/2!*x^2-16/4!*x^4+80/6!*x^6+14464/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012684 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012684() {
    super(0, 2, 2, "tanh((tanh(x)*atan(x)))");
  }
}
