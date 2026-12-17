package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013496 Expansion of e.g.f.: exp(tanh(x)-arctanh(x))=1-4/3!*x^3-8/5!*x^5+160/6!*x^6-992/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013496 extends EgfSequence {

  /** Construct the sequence. */
  public A013496() {
    super(0, "exp((tanh(x)-atanh(x)))");
  }
}
