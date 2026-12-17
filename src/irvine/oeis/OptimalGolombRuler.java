package irvine.oeis;

import irvine.math.z.Z;

/**
 * Marks of an optimal Golomb ruler in lexicographic order, up to reflection.
 * @author Gregory Morse
 */
public class OptimalGolombRuler extends FiniteSequence {

  private final int[] mMin;
  private final int[] mMarks;
  private int mRank;

  private boolean search(final boolean[] used, final int n, final int pos) {
    if (pos == n - 1) {
      return --mRank == 0;
    }
    final int length = mMarks[n - 1];
    // The remaining gaps must be distinct unused distances, and the
    // suffix is itself a ruler whose optimum has already been found.
    int span = 0;
    for (int d = 1, left = n - pos - 1; left > 0; ++d) {
      if (d >= length) {
        return false;
      }
      if (!used[d]) {
        span += d;
        --left;
      }
    }
    int limit = length - Math.max(span, mMin[n - pos]);
    // Orient each ruler with its smaller outside gap first.
    limit = Math.min(limit, pos == 1 ? (length - 1) / 2 : length - mMarks[1] - 1);
    outer:
    for (int x = mMarks[pos - 1] + 1; x <= limit; ++x) {
      final int tail = length - x;
      if (used[tail]) {
        continue;
      }
      for (int j = 0; j < pos; ++j) {
        if (used[x - mMarks[j]] || x - mMarks[j] == tail) {
          continue outer;
        }
      }
      mMarks[pos] = x;
      used[tail] = true;
      for (int j = 0; j < pos; ++j) {
        used[x - mMarks[j]] = true;
      }
      if (search(used, n, pos + 1)) {
        return true;
      }
      for (int j = 0; j < pos; ++j) {
        used[x - mMarks[j]] = false;
      }
      used[tail] = false;
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param marks number of marks
   * @param rank one-based rank among the optimum rulers
   * @param origin first mark
   * @param reflect report the reverse orientation
   */
  protected OptimalGolombRuler(final int offset, final int marks, final int rank, final int origin, final boolean reflect) {
    super(offset, FINITE, new Z[0]);
    mMin = new int[marks + 1];
    mMarks = new int[marks];
    mMin[2] = 1;
    for (int n = 3; n <= marks; ++n) {
      mRank = n == marks ? rank : 1;
      for (int length = n * (n - 1) / 2; ; ++length) {
        final boolean[] used = new boolean[length + 1];
        used[length] = true;
        mMarks[n - 1] = length;
        if (search(used, n, 1)) {
          mMin[n] = length;
          break;
        }
        if (n == marks && mRank < rank) {
          throw new IllegalArgumentException("Rank exceeds number of optimal rulers");
        }
      }
    }
    for (int i = 0; i < marks; ++i) {
      add(Z.valueOf(origin + (reflect ? mMin[marks] - mMarks[marks - 1 - i] : mMarks[i])));
    }
  }
}
