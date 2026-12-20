package irvine.oeis.a002;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A002207 Denominators of logarithmic numbers (also of Gregory coefficients G(n)).
 * @author Sean A. Irvine
 */
public class A002207 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A002207() {
    super(-1, "x/log(1+x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return n + 1;
  }
}
