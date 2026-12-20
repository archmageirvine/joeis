package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A001905 From higher-order Bernoulli numbers: absolute value of numerator of D-number D2n(2n-1).
 * @author Sean A. Irvine
 */
public class A001905 extends EgfSequence {

  /** Construct the sequence. */
  public A001905() {
    super(1, 2, "(x/asinh(x))^2/sqrt(1+x^2)");
  }

  @Override
  public Z a(final long n) {
    return super.a(n).abs();
  }
}
