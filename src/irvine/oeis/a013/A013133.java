package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013133 Expansion of e.g.f.: exp(tanh(x)+tan(x))=1+2*x+4/2!*x^2+8/3!*x^3+16/4!*x^4+64/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013133 extends EgfSequence {

  /** Construct the sequence. */
  public A013133() {
    super(0, "exp((tanh(x)+tan(x)))");
  }
}
