package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012275 Expansion of e.g.f. arcsin(exp(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012275 extends EgfSequence {

  /** Construct the sequence. */
  public A012275() {
    super(0, "asin(exp(x)*log(1+x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
