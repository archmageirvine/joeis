package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012668 arcsin(tanh(x)*tan(x))=2/2!*x^2+232/6!*x^6+647072/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012668 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012668() {
    super(0, 2, 4, "asin((tanh(x)*tan(x)))");
  }
}
