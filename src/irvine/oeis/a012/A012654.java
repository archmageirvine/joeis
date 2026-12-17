package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012654 E.g.f.: sinh(tanh(x)*log(x+1))=2/2!*x^2-3/3!*x^3-10/5!*x^5+280/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012654 extends EgfSequence {

  /** Construct the sequence. */
  public A012654() {
    super(0, "sinh((tanh(x)*log(1+x)))");
  }
}
