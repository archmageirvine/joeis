package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013209 Expansion of e.g.f. log(sech(x) + arctanh(x)).
 * @author Sean A. Irvine
 */
public class A013209 extends EgfSequence {

  /** Construct the sequence. */
  public A013209() {
    super(1, "log(1/cosh(x)+atanh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) - 1;
  }
}
