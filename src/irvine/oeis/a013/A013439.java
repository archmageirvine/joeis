package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013439 Expansion of e.g.f.: exp(tan(x)-log(x+1))=1+1/2!*x^2+9/4!*x^4-8/5!*x^5+225/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013439 extends EgfSequence {

  /** Construct the sequence. */
  public A013439() {
    super(0, "exp((tan(x)-log(1+x)))");
  }
}
