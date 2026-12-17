package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012255 Expansion of e.g.f.: exp(tanh(arcsin(x)))=1+x+1/2!*x^2-3/4!*x^4-4/5!*x^5+21/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012255 extends EgfSequence {

  /** Construct the sequence. */
  public A012255() {
    super(0, "exp(tanh(asin(x)))");
  }
}
