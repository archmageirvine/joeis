package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013488 Expansion of e.g.f.: exp(sinh(x)-log(x+1))=1+1/2!*x^2-1/3!*x^3+9/4!*x^4-33/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013488 extends EgfSequence {

  /** Construct the sequence. */
  public A013488() {
    super(0, "exp((sinh(x)-log(1+x)))");
  }
}
