package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012873 Expansion of e.g.f.: arctan(sech(x)*log(x+1))=x-1/2!*x^2-3/3!*x^3+12/4!*x^4+43/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012873 extends EgfSequence {

  /** Construct the sequence. */
  public A012873() {
    super(1, "atan(log(1+x)/cosh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n - 1;
  }
}
