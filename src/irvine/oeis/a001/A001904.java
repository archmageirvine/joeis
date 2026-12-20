package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A001904 From higher order Bernoulli numbers: absolute value of numerator of D Number D2n(2n).
 * @author Sean A. Irvine
 */
public class A001904 extends EgfSequence {

  /** Construct the sequence. */
  public A001904() {
    super(0, 2, "x/(asinh(x)*sqrt(1+x^2))");
  }

  @Override
  public Z a(final long n) {
    return super.a(n).abs();
  }
}
