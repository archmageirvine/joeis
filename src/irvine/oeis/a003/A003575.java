package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003575 Dowling numbers: e.g.f.: exp(x + (exp(b*x) - 1)/b) with b=3.
 * @author Sean A. Irvine
 */
public class A003575 extends EgfSequence {

  /**
   * Construct the sequence.
   * @param q exponential parameter
   */
  protected A003575(final long q) {
    super(0, "exp(x+(exp(" + q + "*x)-1)/" + q + ")");
  }

  /** Construct the sequence. */
  public A003575() {
    this(3);
  }
}
