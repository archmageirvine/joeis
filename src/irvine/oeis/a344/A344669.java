package irvine.oeis.a344;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.Permutation;

/**
 * A344669 a(n) is the number of preference profiles in the stable marriage problem with n men and n women that generate the maximum possible number of stable matchings.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A344669 extends LambdaSequence {

  // By the rotation poset theorem, every maximal chain rotates cycles
  // of men, giving each man successively worse partners and each woman
  // successively better partners. Ignore constraints between disjoint
  // rotations initially. The resulting ideal count bounds the number
  // of stable matchings. Count only profiles attaining this bound.
  private static final class Search {

    private final int mN;
    private final int[][] mMatch;
    private final int[] mUsed;
    private final int[] mMask;
    private final int[] mPred;
    private final List<int[]> mRanks = new ArrayList<>();
    private int mBest;
    private long mCount;

    private Search(final int n) {
      mN = n;
      final int size = n * (n - 1) / 2 + 2;
      mMatch = new int[size][n];
      mUsed = new int[n];
      mMask = new int[size];
      mPred = new int[size];
      mPred[0] = 1;
      for (int i = 0; i < n; ++i) {
        mMatch[0][i] = i;
        mUsed[i] = 1 << i;
      }
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        mRanks.add(p.clone());
      }
    }

    // Use increasing ranks along the chain for both sides (reverse
    // the women's rankings). For each potential partner store when
    // the current rank first exceeds that partner's rank.
    private List<int[]> thresholds(final int[][] partners, final int person, final int depth) {
      final List<int[]> res = new ArrayList<>();
      outer:
      for (final int[] ranks : mRanks) {
        for (int i = 1; i <= depth; ++i) {
          if (ranks[partners[i][person]] < ranks[partners[i - 1][person]]) {
            continue outer;
          }
        }
        final int[] t = new int[mN];
        for (int q = 0; q < mN; ++q) {
          while (t[q] <= depth && ranks[partners[t[q]][person]] <= ranks[q]) {
            ++t[q];
          }
        }
        res.add(t);
      }
      return res;
    }

    private long count(final List<List<int[]>> men, final List<List<int[]>> women, final int[][] chosen, final int man) {
      if (man < mN) {
        long sum = 0;
        for (final int[] t : men.get(man)) {
          chosen[man] = t;
          sum += count(men, women, chosen, man + 1);
        }
        return sum;
      }
      // A pair cannot block any ideal iff whenever the man wants
      // the woman, she already prefers her current partner to him.
      long product = 1;
      for (int w = 0; w < mN; ++w) {
        int ways = 0;
        outer:
        for (final int[] t : women.get(w)) {
          for (int i = 0; i < mN; ++i) {
            if ((mPred[chosen[i][w]] & (1 << t[i])) == 0) {
              continue outer;
            }
          }
          ++ways;
        }
        product *= ways;
      }
      return product;
    }

    private long profiles(final int depth) {
      final int[][] inverse = new int[depth + 1][mN];
      for (int i = 0; i <= depth; ++i) {
        for (int j = 0; j < mN; ++j) {
          inverse[i][mMatch[i][j]] = j;
        }
      }
      final List<List<int[]>> men = new ArrayList<>();
      final List<List<int[]>> women = new ArrayList<>();
      for (int j = 0; j < mN; ++j) {
        men.add(thresholds(mMatch, j, depth));
        women.add(thresholds(inverse, j, depth));
      }
      mPred[depth + 1] = -1; // Sentinel: the man never prefers this woman.
      return count(men, women, new int[mN][], 0);
    }

    private void rotate(final int k, final int score, final int set, final boolean tally) {
      // Keep the lexicographically first ordering modulo interchanges
      // of adjacent disjoint cycles. Shared women also force precedence:
      // each woman stays with a man until he participates again.
      for (int j = k - 1; j > 0 && (mMask[j] & set) == 0; --j) {
        if (mMask[j] > set) {
          return;
        }
      }
      mMask[k] = set;
      int pred = 1;
      for (int j = 1; j < k; ++j) {
        if ((mMask[j] & set) != 0) {
          pred |= mPred[j];
        }
      }
      mPred[k] = pred | (1 << k);
      for (int i = 0; i < mN; ++i) {
        if ((set & (1 << i)) == 0) {
          mMatch[k][i] = mMatch[k - 1][i];
        }
      }
      // For n <= 5, antichains have size at most two: every cycle
      // uses at least two men. New antichains are this singleton and
      // its pairs with earlier incomparable rotations.
      search(k, score + 1 + k - Integer.bitCount(pred), tally);
    }

    private void cycle(final int k, final int score, final int start, final int last, final int set, final boolean tally) {
      for (int i = start; i < mN; ++i) {
        final int w = mMatch[k - 1][i];
        if ((mUsed[last] & (1 << w)) == 0 && (i == start || (set & (1 << i)) == 0)) {
          mMatch[k][last] = w;
          mUsed[last] |= 1 << w;
          if (i == start) {
            rotate(k, score, set, tally);
          } else {
            cycle(k, score, start, i, set | (1 << i), tally);
          }
          mUsed[last] ^= 1 << w;
        }
      }
    }

    private void search(final int depth, final int score, final boolean tally) {
      if (!tally) {
        mBest = Math.max(mBest, score);
      } else if (score == mBest) {
        mCount += profiles(depth);
        return;
      }
      for (int i = 0; i < mN; ++i) {
        cycle(depth + 1, score, i, i, 1 << i, tally);
      }
    }

    private Z run() {
      search(0, 1, false);
      search(0, 1, true);
      if (mCount == 0) {
        throw new UnsupportedOperationException("rotation bound not attained");
      }
      // Restore the labels of the women in the initial matching.
      return Z.valueOf(mCount).multiply(mRanks.size());
    }
  }

  private static Z compute(final long n) {
    if (n < 1 || n > 5) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search((int) n).run();
  }

  /** Construct the sequence. */
  public A344669() {
    super(1, A344669::compute);
  }
}
