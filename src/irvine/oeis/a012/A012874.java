package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012874 Expansion of e.g.f.: arcsinh(sech(x)*log(x+1))=x-1/2!*x^2-2/3!*x^3+6/4!*x^4+33/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012874 extends EgfSequence {

  /** Construct the sequence. */
  public A012874() {
    super(1, "asinh(log(1+x)/cosh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n - 1;
  }
}
