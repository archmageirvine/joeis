package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013020 Expansion of e.g.f.: tanh(sinh(x)+log(x+1))=2*x-1/2!*x^2-13/3!*x^3+42/4!*x^4+237/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013020 extends EgfSequence {

  /** Construct the sequence. */
  public A013020() {
    super(0, "tanh((sinh(x)+log(1+x)))");
  }
}
