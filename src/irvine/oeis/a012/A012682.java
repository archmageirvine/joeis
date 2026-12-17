package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012682 sinh(tanh(x)*arctan(x))=2/2!*x^2-16/4!*x^4+440/6!*x^6-25856/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012682 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012682() {
    super(0, 2, 2, "sinh((tanh(x)*atan(x)))");
  }
}
