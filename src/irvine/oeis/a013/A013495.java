package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013495 Expansion of e.g.f.: exp(tanh(x)-log(x+1))=1+1/2!*x^2-4/3!*x^3+9/4!*x^4-48/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013495 extends EgfSequence {

  /** Construct the sequence. */
  public A013495() {
    super(0, "exp((tanh(x)-log(1+x)))");
  }
}
