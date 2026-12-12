package irvine.oeis;

import irvine.math.z.Z;

/**
 * Balanced words with consecutive letters adjacent in a path or cycle alphabet.
 * The first letter is fixed. The rising variant also fixes the first step.
 * @author Gregory Morse
 */
public final class BalancedAlphabetWords {

  /** Alphabet and allowed transitions. */
  public enum Mode {
    /** A path with loops. */
    PATH,
    /** A cycle with loops. */
    CYCLE,
    /** A cycle without loops, with the first step fixed. */
    RISING
  }

  private final int mCopies;
  private final int mAlphabet;
  private final Z[][] mBinomial;

  private BalancedAlphabetWords(final int copies, final int alphabet) {
    mCopies = copies;
    mAlphabet = alphabet;
    mBinomial = new Z[copies + 1][];
    for (int n = 0; n <= copies; ++n) {
      mBinomial[n] = new Z[n + 1];
      mBinomial[n][0] = Z.ONE;
      mBinomial[n][n] = Z.ONE;
      for (int k = 1; k < n; ++k) {
        mBinomial[n][k] = mBinomial[n - 1][k - 1].add(mBinomial[n - 1][k]);
      }
    }
  }

  // Given the last-exit tree, order the other exits at this vertex.
  private Z arrangements(final int degree, final int left, final int right, final int parent) {
    final int l = left - (parent < 0 ? 1 : 0);
    final int r = right - (parent > 0 ? 1 : 0);
    final int d = degree - (parent == 0 ? 0 : 1);
    return l < 0 || r < 0 || left + right > degree
      ? null : mBinomial[d][l].multiply(mBinomial[d - l][r]);
  }

  private void append(final Z[] next, final Z count, final int left, final int out, final int net,
                      final int parent, final boolean last, final int lastRight) {
    final int low = last ? lastRight : Math.max(net, 0);
    final int high = last ? lastRight : out - left;
    for (int right = low; right <= high; ++right) {
      final int reverse = right - net;
      if (reverse >= 0 && reverse <= mCopies) {
        final Z local = arrangements(out, left, right, parent);
        if (local != null) {
          final Z add = count.multiply(local);
          next[reverse] = next[reverse] == null ? add : next[reverse].add(add);
        }
      }
    }
  }

  private Z path() {
    Z[] before = new Z[mCopies + 1];
    Z[] after = new Z[mCopies + 1];
    before[0] = Z.ONE;
    // The last exits point right before the endpoint and left after it.
    // Across an edge the net flow is one until the endpoint, then zero.
    for (int v = 0; v < mAlphabet; ++v) {
      final boolean last = v == mAlphabet - 1;
      final Z[] nextBefore = new Z[mCopies + 1];
      final Z[] nextAfter = new Z[mCopies + 1];
      for (int left = 0; left <= mCopies; ++left) {
        if (before[left] != null) {
          append(nextBefore, before[left], left, mCopies, 1, 1, last, 0);
          append(nextAfter, before[left], left, mCopies - 1, 0, 0, last, 0);
        }
        if (after[left] != null) {
          append(nextAfter, after[left], left, mCopies, 0, -1, last, 0);
        }
      }
      before = nextBefore;
      after = nextAfter;
    }
    return after[0] == null ? Z.ZERO : after[0];
  }

  private Z lap(final int[] degree, final int[] drift, final int[] parent,
                final int left, final int right, final boolean loops) {
    final int circulation = right - left;
    if (!loops) {
      // Without loops, conservation determines all remaining edge counts.
      int back = left;
      Z total = Z.ONE;
      for (int v = 0; v < mAlphabet; ++v) {
        final int forward = degree[v] - back;
        if (forward < 0 || v == mAlphabet - 1 && forward != right) {
          return Z.ZERO;
        }
        final Z local = arrangements(degree[v], back, forward, parent[v]);
        back = forward - drift[v] - circulation;
        if (local == null || back < 0 || back > mCopies) {
          return Z.ZERO;
        }
        total = total.multiply(local);
      }
      return back == left ? total : Z.ZERO;
    }
    Z[] layer = new Z[mCopies + 1];
    layer[left] = Z.ONE;
    for (int v = 0; v < mAlphabet; ++v) {
      final Z[] next = new Z[mCopies + 1];
      for (int back = 0; back <= mCopies; ++back) {
        if (layer[back] != null) {
          append(next, layer[back], back, degree[v], drift[v] + circulation, parent[v],
            v == mAlphabet - 1, right);
        }
      }
      layer = next;
    }
    return layer[left] == null ? Z.ZERO : layer[left];
  }

  private Z cycle(final boolean loops) {
    Z total = Z.ZERO;
    final int[] degree = new int[mAlphabet];
    final int[] drift = new int[mAlphabet];
    final int[] parent = new int[mAlphabet];
    final int start = loops ? 0 : 1;
    for (int end = 0; end < mAlphabet; ++end) {
      for (int v = 0; v < mAlphabet; ++v) {
        degree[v] = mCopies - (v == end ? 1 : 0) - (!loops && v == 0 ? 1 : 0);
        drift[v] = (v >= start ? 1 : 0) - (v >= end ? 1 : 0);
      }
      // Each last-exit tree chooses one edge of the undirected cycle to omit.
      for (int first = 0; first < mAlphabet; ++first) {
        final int root = (end - first + mAlphabet) % mAlphabet;
        for (int v = 0; v < mAlphabet; ++v) {
          parent[v] = Integer.compare(root, (v - first + mAlphabet) % mAlphabet);
        }
        for (int left = 0; left <= degree[0]; ++left) {
          for (int right = 0; right <= degree[mAlphabet - 1]; ++right) {
            total = total.add(lap(degree, drift, parent, left, right, loops));
          }
        }
      }
    }
    return total;
  }

  /**
   * Count words with a specified common letter multiplicity.
   * @param copies occurrences of each letter
   * @param alphabet size of the alphabet
   * @param mode the alphabet and allowed transitions
   * @return the number of words
   */
  public static Z count(final int copies, final int alphabet, final Mode mode) {
    if (copies == 0 || alphabet == 0) {
      return Z.ONE;
    }
    if (mode == Mode.RISING) {
      if (copies == 1 || alphabet == 2) {
        return Z.ONE;
      }
      if (alphabet == 1) {
        return Z.ZERO;
      }
    } else if (alphabet == 1) {
      return Z.ONE;
    }
    final BalancedAlphabetWords counter = new BalancedAlphabetWords(copies, alphabet);
    return mode == Mode.PATH || alphabet == 2 ? counter.path() : counter.cycle(mode != Mode.RISING);
  }
}
