package irvine.oeis.a152;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A152816 Minimum positive initial term of a minimum length n-fold stapled sequence.
 * @author Georg Fischer
 */
public class A152816 extends Sequence0 {

  private final boolean mLengthOnly;
  private int mN = -1;
  private int[] mDegree;
  private int[][] mEdges;
  private boolean[] mFree;
  private Z mBest;

  protected A152816(final boolean lengthOnly) {
    mLengthOnly = lengthOnly;
  }

  /** Construct the sequence. */
  public A152816() {
    this(false);
  }

  private void update(final int a, final int p, final int delta) {
    for (int i = a; i < mDegree.length; i += p) {
      for (int j = i + p; j < mDegree.length; j += p) {
        // Several primes may certify the same edge.
        mEdges[i][j] += delta;
        if (mEdges[i][j] == (delta > 0 ? 1 : 0)) {
          mDegree[i] += delta;
          mDegree[j] += delta;
        }
      }
    }
  }

  private void search(final Z start, final Z modulus) {
    if (mBest != null && (mLengthOnly || start.compareTo(mBest) >= 0)) {
      return;
    }
    final int len = mDegree.length;
    int pos = -1;
    int need = 0;
    for (int i = 0; i < len; ++i) {
      if (mDegree[i] < mN) {
        need += mN - mDegree[i];
        // Central positions have the fewest possible prime divisors to share.
        if (pos < 0 || Math.abs(2 * i + 1 - len) < Math.abs(2 * pos + 1 - len)) {
          pos = i;
        }
      }
    }
    if (pos < 0) {
      mBest = start;
      return;
    }
    // Bound the degree gain by the best residue for each remaining prime.
    for (int p = 2; p < len; ++p) {
      if (mFree[p]) {
        int best = 0;
        for (int a = 0; a < p && a + p < len; ++a) {
          final int gain = (len - 1 - a) / p;
          int total = 0;
          for (int i = a; i < len; i += p) {
            total += Math.min(gain, Math.max(0, mN - mDegree[i]));
          }
          best = Math.max(best, total);
        }
        need -= best;
      }
    }
    if (need > 0) {
      return;
    }
    // Some unused prime must divide start + pos and another member.
    for (int p = 2; p < len; ++p) {
      if (mFree[p] && pos % p + p < len) {
        final Z prime = Z.valueOf(p);
        final Z k = start.add(pos).negate().multiply(modulus.modInverse(prime)).mod(prime);
        mFree[p] = false;
        update(pos % p, p, 1);
        search(start.add(modulus.multiply(k)), modulus.multiply(p));
        update(pos % p, p, -1);
        mFree[p] = true;
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mBest = null;
    for (int len = mN + 1; ; ++len) {
      mDegree = new int[len];
      mEdges = new int[len][len];
      mFree = new boolean[len];
      for (int p = 2; p < len; ++p) {
        mFree[p] = Predicates.PRIME.is(p);
      }
      search(Z.ONE, Z.ONE);
      if (mBest != null) {
        return mLengthOnly ? Z.valueOf(len) : mBest;
      }
    }
  }
}
