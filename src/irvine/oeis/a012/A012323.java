package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012323 Expansion of e.g.f.: tanh(arcsin(x)*exp(x))=x+2/2!*x^2+2/3!*x^3-16/4!*x^4-160/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012323 extends EgfSequence {

  /** Construct the sequence. */
  public A012323() {
    super(0, "tanh((asin(x)*exp(x)))");
  }
}
