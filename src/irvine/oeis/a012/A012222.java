package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012222 Expansion of e.g.f.: exp(arctan(tanh(x)))=1+x+1/2!*x^2-3/3!*x^3-15/4!*x^4+41/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012222 extends EgfSequence {

  /** Construct the sequence. */
  public A012222() {
    super(0, "exp(atan(tanh(x)))");
  }
}
