package irvine.oeis.a337;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A337126 Irregular triangular array read by rows.  T(n,k) is the number of permutations of {1,2,...,n} with descent set {1,3,5,...,m} (where m is the greatest odd integer less than n) that have exactly k inversions, n=0, k=0, or n&gt;0, 0&lt;=k&lt;=ceiling((n-1)^2/2).
 * @author Gregory Morse
 */
public class A337126 extends Sequence0 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private List<Polynomial<Z>> mRanks = List.of(RING.one());
  private Polynomial<Z> mRow = RING.one();
  private int mN = -1;
  private int mK = 0;
  private int mLast = -1;

  private void advance() {
    if (++mN > 1) {
      final int n = mN - 1;
      final boolean down = (n & 1) == 1;
      final List<Polynomial<Z>> next = new ArrayList<>(Collections.nCopies(n + 1, RING.zero()));
      Polynomial<Z> sum = RING.zero();
      mRow = RING.zero();
      for (int r = 0; r <= n; ++r) {
        final int rank = down ? n - r : r;
        // Scan the allowed old end ranks by a prefix or suffix sum.
        // The new last element creates one inversion with each larger value.
        final Polynomial<Z> f = sum.shift(n - rank);
        next.set(rank, f);
        mRow = RING.add(mRow, f);
        if (r < n) {
          sum = RING.add(sum, mRanks.get(down ? rank - 1 : rank));
        }
      }
      mRanks = next;
    }
    mK = 0;
    final long n = Math.max(0, mN - 1);
    mLast = Math.toIntExact((n * n + 1) / 2);
  }

  @Override
  public Z next() {
    if (mK > mLast) {
      advance();
    }
    return mRow.coeff(mK++);
  }
}
