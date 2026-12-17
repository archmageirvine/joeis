package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012936 Expansion of e.g.f.: exp(tan(x)+sin(x))=1+2*x+4/2!*x^2+9/3!*x^3+24/4!*x^4+89/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012936 extends EgfSequence {

  /** Construct the sequence. */
  public A012936() {
    super(0, "exp((tan(x)+sin(x)))");
  }
}
