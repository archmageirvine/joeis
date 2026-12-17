package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013351 Expansion of e.g.f.: exp(sin(x)-tan(x))=1-3/3!*x^3-15/5!*x^5+90/6!*x^6-273/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013351 extends EgfSequence {

  /** Construct the sequence. */
  public A013351() {
    super(0, "exp((sin(x)-tan(x)))");
  }
}
