package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012663 Expansion of e.g.f.: sech(tanh(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-11/4!*x^4+100/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012663 extends EgfSequence {

  /** Construct the sequence. */
  public A012663() {
    super(0, "sech((tanh(x)*exp(x)))");
  }
}
