package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403508 Smallest possible largest element of n prime quadruplets (b, b+2, b+6, b+8) whose first elements b, b+d, ..., b+(n-1)*d form an arithmetic progression with d &gt; 8.
 * @author Sean A. Irvine
 */
public class A403508 extends Sequence0 {

  private int mN = 0;
  private long mLastPrime = 1;
  private long mLimit = 1024;

  // First elements of prime quadruplets.
  private final List<Long> mQ = new ArrayList<>();
  private final Set<Long> mQSet = new HashSet<>();

  /**
   * Extend the list of prime quadruplets without rebuilding it.
   * @param limit required lower bound on the search range
   */
  private void extend(final long limit) {
    while (mLastPrime < limit) {
      mLastPrime = Functions.NEXT_PRIME.l(mLastPrime);
      final long p = mLastPrime;
      if (Predicates.PRIME.is(p + 2) && Predicates.PRIME.is(p + 6) && Predicates.PRIME.is(p + 8)) {
        mQ.add(p);
        mQSet.add(p);
      }
    }
  }

  /**
   * Search for an answer whose endpoint is at most limit+8.
   * @param n progression length
   * @param limit search limit
   * @return best endpoint, or null if none found
   */
  private Z search(final int n, final long limit) {
    final Z ceiling = Z.valueOf(limit).add(8);
    Z best = null;
    for (int i = 0; i < mQ.size(); ++i) {
      final long b = mQ.get(i);
      for (int k = i + 1; k < mQ.size(); ++k) {
        final long c = mQ.get(k);
        final long d = c - b;
        if (d <= 8) {
          continue;
        }
        final Z last = Z.valueOf(b).add(Z.valueOf(d).multiply(n - 1L)).add(8);
        // Later c values give strictly larger endpoints.
        if (last.compareTo(ceiling) > 0) {
          break;
        }
        if (best != null && last.compareTo(best) >= 0) {
          break;
        }
        boolean ok = true;
        for (int j = 1; j < n; ++j) {
          if (!mQSet.contains(b + j * d)) {
            ok = false;
            break;
          }
        }
        if (ok) {
          best = last;
        }
      }
    }
    return best;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.valueOf(13);
    }
    while (true) {
      extend(mLimit);
      final Z result = search(mN, mLimit);
      if (result != null) {
        return result;
      }
      if (mLimit > Long.MAX_VALUE / 2 - 8) {
        throw new ArithmeticException("Prime search exceeds long range");
      }
      mLimit *= 2;
    }
  }
}
