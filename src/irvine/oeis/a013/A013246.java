package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013246 E.g.f.: sin(log(x+1)-arctan(x)) = -1/2!*x^2+4/3!*x^3-6/4!*x^4-105/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013246 extends EgfSequence {

  /** Construct the sequence. */
  public A013246() {
    super(0, "sin((log(1+x)-atan(x)))");
  }
}
