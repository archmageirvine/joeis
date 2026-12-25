package irvine.oeis.a094;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A094950 Number of integer coefficients in n-th Bernoulli polynomial (including zeros).
 * @author Gregory Morse
 */
public class A094950 extends Sequence0 {

  private final List<Z> mPascal = new ArrayList<>();
  private final List<Z> mDenominators = new ArrayList<>();
  private final Fast mPrime = new Fast();

  private Z denominator(final int k) {
    if (k < 2) {
      return k == 0 ? Z.ONE : Z.TWO;
    }
    if ((k & 1) != 0) {
      return Z.ONE;
    }
    // Von Staudt--Clausen: multiply the primes p for which p-1 divides k.
    Z product = Z.ONE;
    for (int d = 1; d <= k / d; ++d) {
      if (k % d == 0) {
        if (mPrime.isPrime(d + 1L)) {
          product = product.multiply(d + 1L);
        }
        final int q = k / d;
        if (q != d && mPrime.isPrime(q + 1L)) {
          product = product.multiply(q + 1L);
        }
      }
    }
    return product;
  }

  @Override
  public Z next() {
    final int n = mPascal.size();
    mPascal.add(Z.ONE);
    for (int k = n - 1; k > 0; --k) {
      mPascal.set(k, mPascal.get(k).add(mPascal.get(k - 1)));
    }
    mDenominators.add(denominator(n));
    int total = 0;
    for (int k = 0; k <= n; ++k) {
      final Z d = mDenominators.get(k);
      if (d.equals(Z.ONE) || mPascal.get(k).mod(d).isZero()) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }
}
