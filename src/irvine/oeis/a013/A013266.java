package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013266 E.g.f.: arctanh(log(x+1)-sinh(x)) = -1/2!*x^2 + 1/3!*x^3 - 6/4!*x^4 + 23/5!*x^5 - ...
 * @author Sean A. Irvine
 */
public class A013266 extends EgfSequence {

  /** Construct the sequence. */
  public A013266() {
    super(0, "atanh((log(1+x)-sinh(x)))");
  }
}
