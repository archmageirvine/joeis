package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.util.Permutation;

/**
 * Distribution of the number of stable matchings over all strict preference profiles.
 * @author Gregory Morse
 */
public final class StableMatchingProfiles {

  private final int[][] mPerms;
  private final int[][] mMen;
  private final int[][] mAllowed;
  private final long[] mCounts;

  private StableMatchingProfiles(final int n) {
    if (n < 1 || n > 4) {
      throw new UnsupportedOperationException("Matchings must fit in an int mask");
    }
    final List<int[]> permutations = new ArrayList<>();
    final Permutation perm = new Permutation(n);
    int[] p;
    while ((p = perm.next()) != null) {
      permutations.add(p.clone());
    }
    mPerms = permutations.toArray(new int[0][]);
    mMen = new int[n][];
    mAllowed = new int[n][mPerms.length];
    mCounts = new long[mPerms.length + 1];
  }

  private void prepare() {
    // Each permutation is either a vector of ranks or a matching from women to men.
    for (int w = 0; w < mMen.length; ++w) {
      Arrays.fill(mAllowed[w], 0);
      for (int j = 0; j < mPerms.length; ++j) {
        final int[] match = mPerms[j];
        int i = 0;
        for (final int[] ranks : mPerms) {
          boolean stable = true;
          for (int k = 0; k < match.length; ++k) {
            final int man = match[k];
            if (mMen[man][w] < mMen[man][k] && ranks[man] < ranks[match[w]]) {
              stable = false;
              break;
            }
          }
          if (stable) {
            mAllowed[w][i] |= 1 << j;
          }
          ++i;
        }
      }
    }
  }

  private void women(final int w, final int mask, final long weight) {
    if (w == mMen.length) {
      mCounts[Integer.bitCount(mask)] += weight;
    } else if ((mask & (mask - 1)) == 0) {
      // Every completion has a stable matching, so the sole survivor must persist.
      long mult = weight;
      for (int k = w; k < mMen.length; ++k) {
        mult *= mPerms.length;
      }
      mCounts[1] += mult;
    } else {
      for (final int allowed : mAllowed[w]) {
        women(w + 1, mask & allowed, weight);
      }
    }
  }

  private void men(final int depth, final int first, final int run, final long weight) {
    if (depth == mMen.length) {
      prepare();
      women(0, (1 << mPerms.length) - 1, weight);
    } else {
      for (int j = first; j < mPerms.length; ++j) {
        mMen[depth] = mPerms[j];
        final int copies = j == first ? run + 1 : 1;
        men(depth + 1, j, copies, weight * depth / copies);
      }
    }
  }

  /**
   * Count profiles by number of stable matchings, starting at one.
   * @param n number of couples
   * @return the distribution through the last nonzero entry
   */
  public static long[] distribution(final int n) {
    final StableMatchingProfiles profiles = new StableMatchingProfiles(n);
    // Relabel women to fix the first man's order, then sort the remaining men's orders.
    profiles.mMen[0] = profiles.mPerms[0];
    profiles.men(1, 0, 0, profiles.mPerms.length);
    int last = profiles.mCounts.length - 1;
    while (profiles.mCounts[last] == 0) {
      --last;
    }
    return Arrays.copyOfRange(profiles.mCounts, 1, last + 1);
  }
}
