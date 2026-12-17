package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013468 Expansion of e.g.f.: exp(cos(x)-exp(x))=1-x-1/2!*x^2+4/3!*x^3+5/4!*x^4-32/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013468 extends EgfSequence {

  /** Construct the sequence. */
  public A013468() {
    super(0, "exp((cos(x)-exp(x)))");
  }
}
