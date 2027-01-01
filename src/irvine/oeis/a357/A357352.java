package irvine.oeis.a357;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A357352 Number of partitions of n into distinct positive triangular numbers such that the number of parts is a triangular number.
 * @author Gregory Morse
 */
public class A357352 extends Sequence0 {

  private final IntPredicate mAllowed;
  private int mN = -1;
  private Z[] mCounts = new Z[0];

  protected A357352(final IntPredicate allowed) {
    mAllowed = allowed;
  }

  /** Construct the sequence. */
  public A357352() {
    this(k -> Predicates.TRIANGULAR.is(k));
  }

  private void build(final int limit) {
    // Rows indexed by part count. Promote individual coefficients on overflow.
    final List<long[]> small = new ArrayList<>();
    final List<Z[]> large = new ArrayList<>();
    small.add(new long[limit + 1]);
    large.add(new Z[limit + 1]);
    small.get(0)[0] = 1;
    int least = 0;
    for (int p = 1; p <= limit; ++p) {
      if (mAllowed.test(p)) {
        if (least <= limit - p) {
          least += p;
          small.add(new long[limit + 1]);
          large.add(new Z[limit + 1]);
        }
        for (int k = small.size() - 1; k > 0; --k) {
          final long[] prev = small.get(k - 1);
          final long[] row = small.get(k);
          for (int n = p; n <= limit; ++n) {
            final long add = prev[n - p];
            if (add != 0) {
              if (add > 0 && row[n] >= 0 && row[n] <= Long.MAX_VALUE - add) {
                row[n] += add;
              } else {
                final Z old = row[n] < 0 ? large.get(k)[n] : Z.valueOf(row[n]);
                large.get(k)[n] = old.add(add < 0 ? large.get(k - 1)[n - p] : Z.valueOf(add));
                row[n] = -1;
              }
            }
          }
        }
      }
    }
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    for (int k = 0; k < small.size(); ++k) {
      if (mAllowed.test(k)) {
        for (int n = 0; n <= limit; ++n) {
          final long v = small.get(k)[n];
          mCounts[n] = mCounts[n].add(v < 0 ? large.get(k)[n] : Z.valueOf(v));
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      build(2 * mN);
    }
    return mCounts[mN];
  }
}
