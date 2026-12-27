package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000275;

/**
 * A336606 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = exp(x) / BesselJ(0,2*sqrt(x)).
 * @author Gregory Morse
 */
public class A336606 extends A000275 {

  private final boolean mPositive;

  /** Construct the sequence. */
  public A336606() {
    this(true);
  }

  /**
   * Choose between multiplying the reciprocal by exp(x) and exp(-x).
   * @param positive true for exp(x)
   */
  protected A336606(final boolean positive) {
    mPositive = positive;
  }

  @Override
  public Z next() {
    super.next();
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final Z term = Binomial.binomial(mN, k).square().multiply(Functions.FACTORIAL.z(k)).multiply(mA.get(mN - k));
      sum = sum.signedAdd(mPositive || (k & 1) == 0, term);
    }
    return sum;
  }
}
