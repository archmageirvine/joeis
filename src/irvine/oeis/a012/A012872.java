package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012872 Expansion of e.g.f.: arcsin(sech(x)*log(x+1))=x-1/2!*x^2-6/4!*x^4+43/5!*x^5-195/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012872 extends EgfSequence {

  /** Construct the sequence. */
  public A012872() {
    super(1, "asin(log(1+x)/cosh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n - 1;
  }
}
