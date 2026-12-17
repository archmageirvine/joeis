package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013494 exp(arcsinh(x)-arctanh(x)) = 1-3/3!*x^3-15/5!*x^5+90/6!*x^6-945/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013494 extends EgfSequence {

  /** Construct the sequence. */
  public A013494() {
    super(0, "exp((asinh(x)-atanh(x)))");
  }
}
