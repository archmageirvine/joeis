package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013227 Expansion of e.g.f.: sinh(log(x+1)-arcsin(x))=-1/2!*x^2+1/3!*x^3-6/4!*x^4+15/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013227 extends EgfSequence {

  /** Construct the sequence. */
  public A013227() {
    super(0, "sinh((log(1+x)-asin(x)))");
  }
}
