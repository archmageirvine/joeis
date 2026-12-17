package irvine.oeis.a002;

import irvine.oeis.gf.GfSequence;

/**
 * A002206 Numerators of logarithmic numbers (also of Gregory coefficients G(n)).
 * @author Sean A. Irvine
 */
public class A002206 extends GfSequence {

  /** Construct the sequence. */
  public A002206() {
    super(-1, "1/(log(1+x)/x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
