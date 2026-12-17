package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013299 Expansion of e.g.f. -sinh(log(x+1) - arctanh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A013299 extends EgfSequence {

  /** Construct the sequence. */
  public A013299() {
    super(0, 2, "sinh(atanh(x)-log(1+x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 2;
  }
}
