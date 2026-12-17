package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013484 arcsin(cos(x)-sech(x))=-4/4!*x^4+60/6!*x^6-1384/8!*x^8+50520/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013484 extends EgfSequence {

  /** Construct the sequence. */
  public A013484() {
    super(0, 2, "asin(cos(x)-sech(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 4;
  }
}
