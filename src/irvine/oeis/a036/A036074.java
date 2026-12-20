package irvine.oeis.a036;

import irvine.oeis.gf.EgfSequence;

/**
 * A036074 Expansion of e.g.f. exp((exp(p*x) - p - 1)/p + exp(x)) for p=4.
 * @author Sean A. Irvine
 */
public class A036074 extends EgfSequence {

  /**
   * Construct the sequence.
   * @param p exponential parameter
   */
  protected A036074(final int p) {
    super(0, "exp(exp(x)-1+(exp(" + p + "*x)-1)/" + p + ")");
  }

  /** Construct the sequence. */
  public A036074() {
    this(4);
  }
}
