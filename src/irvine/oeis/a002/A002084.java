package irvine.oeis.a002;

import irvine.oeis.gf.EgfSequence;

/**
 * A002084 Sinh(x) / cos(x) = Sum_{n&gt;=0} a(n)*x^(2n+1)/(2n+1)!.
 * @author Sean A. Irvine
 */
public class A002084 extends EgfSequence {

  /** Construct the sequence. */
  public A002084() {
    super(0, 2, "sinh(x)/cos(x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }
}
