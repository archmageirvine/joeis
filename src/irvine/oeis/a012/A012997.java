package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012997 Expansion of e.g.f.: exp(arctan(x)+tan(x))=1+2*x+4/2!*x^2+8/3!*x^3+16/4!*x^4+72/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012997 extends EgfSequence {

  /** Construct the sequence. */
  public A012997() {
    super(0, "exp((atan(x)+tan(x)))");
  }
}
