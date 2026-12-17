package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013125 Expansion of E.g.f.: tanh(tanh(x)+log(x+1))=2*x-1/2!*x^2-16/3!*x^3+42/4!*x^4+492/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013125 extends EgfSequence {

  /** Construct the sequence. */
  public A013125() {
    super(0, "tanh((tanh(x)+log(1+x)))");
  }
}
