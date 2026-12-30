package irvine.oeis.a369;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A369169 Terms k of A025487 such that A000005(k) = A000688(k).
 * @author Gregory Morse
 */
public class A369169 extends Sequence1 {

  private final TreeSet<Z> mTerms = new TreeSet<>();
  private Z mLimit = Z.ONE;
  private int mWidth = 0;

  // Append primes with nonincreasing exponents. Each exponent e multiplies
  // the ratio of abelian groups to divisors by p(e)/(e+1), at least 1/2.
  private void search(final Z k, final int i, final int max, final Z groups, final Z divisors, final Z lower) {
    if (groups.equals(divisors) && k.compareTo(lower) >= 0) {
      mTerms.add(k);
    }
    if (i > mWidth || groups.compareTo(divisors.shiftLeft(mWidth - i + 1)) > 0) {
      return;
    }
    final Z p = Functions.PRIME.z(i);
    Z v = k;
    for (int e = 1; e <= max; ++e) {
      v = v.multiply(p);
      if (v.compareTo(mLimit) >= 0) {
        break;
      }
      final Z g = groups.multiply(Functions.PARTITIONS.z(e));
      final Z d = divisors.multiply(e + 1);
      // If e <= 4, none of the remaining factors can increase the ratio.
      if (e > 4 || g.compareTo(d) >= 0) {
        search(v, i + 1, e, g, d, lower);
      }
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      final Z lower = mLimit;
      mLimit = mLimit.shiftLeft(16);
      while (Functions.PRIMORIAL_COUNT.z(mWidth + 1).compareTo(mLimit) < 0) {
        ++mWidth;
      }
      search(Z.ONE, 1, mLimit.bitLength() - 1, Z.ONE, Z.ONE, lower);
    }
    return mTerms.pollFirst();
  }
}
