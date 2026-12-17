package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013360 Expansion of e.g.f.: exp(sin(x)-arctan(x))=1+1/3!*x^3-23/5!*x^5+10/6!*x^6+719/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013360 extends EgfSequence {

  /** Construct the sequence. */
  public A013360() {
    super(0, "exp((sin(x)-atan(x)))");
  }
}
