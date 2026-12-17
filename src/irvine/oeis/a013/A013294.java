package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013294 sin(log(x+1)-arctanh(x))=-1/2!*x^2-6/4!*x^4-105/6!*x^6-3780/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013294 extends EgfSequence {

  /** Construct the sequence. */
  public A013294() {
    super(0, 2, "sin(atanh(x)-log(1+x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 2;
  }
}
