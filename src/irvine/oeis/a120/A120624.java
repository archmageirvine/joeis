package irvine.oeis.a120;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120624 Numbers n such that the n-th Catalan number C(2n,n)/(n+1) is divisible by 2n.
 * @author Gregory Morse
 */
public class A120624 extends Sequence1 {

  private final int mMultiplier;
  private long mN;

  protected A120624(final int multiplier) {
    mMultiplier = multiplier;
  }

  /** Construct the sequence. */
  public A120624() {
    this(2);
  }

  private boolean is(final long n) {
    // By Kummer, the valuation of binomial(2n,n) counts carries in n + n.
    final FactorSequence fs = Jaguar.factor(Z.valueOf(n).multiply(n + 1).multiply(mMultiplier));
    for (final Z prime : fs.toZArray()) {
      final long p = prime.longValueExact();
      int need = fs.getExponent(prime);
      long carry = 0;
      for (long k = n; k != 0 && need > 0; k /= p) {
        final long d = k % p;
        carry = d >= p - d - carry ? 1 : 0;
        need -= (int) carry;
      }
      if (need > 0) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (!is(++mN)) {
      // Search.
    }
    return Z.valueOf(mN);
  }
}
