package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012672 arcsinh(tanh(x)*tan(x)) = 2/2!*x^2-8/6!*x^6+82592/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012672 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012672() {
    super(0, 2, 4, "asinh((tanh(x)*tan(x)))");
  }
}
