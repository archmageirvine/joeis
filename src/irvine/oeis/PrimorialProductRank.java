package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a002.A002110;

/**
 * Counts products of primorials up to a bound, without generating A025487 to that bound.
 * @author Gregory Morse
 */
public final class PrimorialProductRank {
  private final Sequence mPrimorials = new A002110().skip();
  private final List<Z> mBasis = new ArrayList<>();

  private Z count(final int k, final Z limit) {
    if (k <= 0) {
      return Z.valueOf(limit.bitLength()); // Powers of 2, starting with 1.
    }
    final Z p = mBasis.get(k);
    if (p.compareTo(limit) > 0) {
      return count(k - 1, limit);
    }
    Z total = Z.ZERO;
    for (Z q = limit; !q.isZero(); q = q.divide(p)) {
      total = total.add(count(k - 1, q));
    }
    return total;
  }

  /**
   * Get the number of products not exceeding a bound.
   * @param limit upper bound
   * @return the rank, counting the empty product 1
   */
  public Z rank(final Z limit) {
    if (limit.signum() <= 0) {
      return Z.ZERO;
    }
    while (mBasis.isEmpty() || mBasis.get(mBasis.size() - 1).compareTo(limit) <= 0) {
      mBasis.add(mPrimorials.next());
    }
    int k = mBasis.size() - 2;
    while (k >= 0 && mBasis.get(k).compareTo(limit) > 0) {
      --k;
    }
    // Consecutive differences of the prime exponents recover the
    // multiplicities of these generators, so there is no double count.
    return count(k, limit);
  }
}
