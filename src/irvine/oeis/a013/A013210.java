package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013210 Expansion of e.g.f.: sin(log(x+1) - sin(x)) = -1/2!*x^2+3/3!*x^3-6/4!*x^4+23/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013210 extends EgfSequence {

  /** Construct the sequence. */
  public A013210() {
    super(0, "sin((log(1+x)-sin(x)))");
  }
}
