package irvine.oeis.a067;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A067621 Let t = coefficient of x^(2n+1) in expansion of sin(x)/(1-x^2); a(n)=denominator(t)-numerator(t).
 * @author Sean A. Irvine
 */
public class A067621 extends GfSequence {

  /** Construct the sequence. */
  public A067621() {
    super(0, 2, "sin(x)/(1-x^2)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), 1);
  }

  @Override
  public Z a(final long n) {
    final Q c = q(n);
    return c.den().subtract(c.num());
  }
}
