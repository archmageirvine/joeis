package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013217 E.g.f.: tanh(log(x+1)-sin(x))=-1/2!*x^2+3/3!*x^3-6/4!*x^4+23/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013217 extends EgfSequence {

  /** Construct the sequence. */
  public A013217() {
    super(0, "tanh((log(1+x)-sin(x)))");
  }
}
