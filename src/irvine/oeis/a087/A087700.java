package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087700 a(1) = 1, a(n) = smallest number such that the n-th partial concatenation has n divisors.
 * @author Sean A. Irvine
 */
public class A087700 extends Sequence1 {

  private int mN = 0;
  private Z mConcat = Z.ZERO;

  /*
   * Find the smallest prime k-th power in (lo, hi).
   */
  private static Z findPrimePower(final Z lo, final Z hi, final int k) {
    Z p = lo.root(k);
    if (p.pow(k).compareTo(lo) <= 0) {
      p = p.add(Z.ONE);
    }

    final Z upper = hi.subtract(Z.ONE).root(k);

    while (p.compareTo(upper) <= 0) {
      if (p.isProbablePrime(100)) {
        return p.pow(k);
      }
      p = p.add(Z.ONE);
    }
    return null;
  }

  @Override
  public Z next() {
    ++mN;

    if (mN == 1) {
      mConcat = Z.ONE;
      return Z.ONE;
    }

    final boolean primeIndex = Predicates.PRIME.is(mN);

    // Search suffix lengths in increasing order.
    for (int digits = 1; ; ++digits) {
      final Z scale = Z.TEN.pow(digits);
      final Z lo = mConcat.multiply(scale);
      final Z hi = mConcat.add(Z.ONE).multiply(scale);

      if (primeIndex) {
        // Exactly mN divisors implies a prime (mN-1)-th power.
        final Z result = findPrimePower(lo, hi, mN - 1);
        if (result != null) {
          final Z suffix = result.subtract(lo);
          mConcat = result;
          return suffix;
        }
        continue;
      }

      // General brute-force search for composite indices.
      for (Z k = Z.ONE; k.compareTo(scale) < 0; k = k.add(Z.ONE)) {
        final Z candidate = lo.add(k);
        if (Functions.SIGMA0.i(candidate) == mN) {
          mConcat = candidate;
          return k;
        }
      }
    }
  }
}
