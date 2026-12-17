package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013129 Expansion of e.g.f.: exp(tanh(x)+sin(x))=1+2*x+4/2!*x^2+5/3!*x^3-8/4!*x^4-71/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013129 extends EgfSequence {

  /** Construct the sequence. */
  public A013129() {
    super(0, "exp((tanh(x)+sin(x)))");
  }
}
