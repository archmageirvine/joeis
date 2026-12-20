package irvine.oeis.a051;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A051781 Denominators of Taylor series expansion of (exp(1-exp(x))-1)/(1-exp(x)).
 * @author Sean A. Irvine
 */
public class A051781 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A051781() {
    super(0, new A051780().s());
  }
}
