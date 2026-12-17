package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012276 Expansion of e.g.f. arctan(exp(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012276 extends EgfSequence {

  /** Construct the sequence. */
  public A012276() {
    super(0, "atan(exp(x)*log(1+x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
