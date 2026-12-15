package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Restricted-growth words avoiding specified consecutive equality patterns.
 * Remember the number of letters introduced and the equality pattern of
 * the suffix, not the actual names of its letters.
 * @author Gregory Morse
 */
public class RestrictedGrowthAvoidance extends Sequence1 {

  private final boolean mTable;
  private final Set<String> mForbidden;
  private final int mWidth;
  private final List<Z[]> mRows = new ArrayList<>();
  private Map<String, Z[]> mCounts = new HashMap<>();
  private int mLength = 0;
  private int mDiagonal = 0;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param table read by antidiagonals, otherwise take the main diagonal
   * @param forbidden canonical equality patterns of the same length
   */
  protected RestrictedGrowthAvoidance(final boolean table, final String... forbidden) {
    mTable = table;
    mForbidden = new HashSet<>(List.of(forbidden));
    mWidth = forbidden[0].length();
    mCounts.put("", new Z[] {Z.ONE});
  }

  private static String normalize(final String word) {
    final StringBuilder letters = new StringBuilder();
    final StringBuilder result = new StringBuilder();
    for (int i = 0; i < word.length(); ++i) {
      final String letter = word.substring(i, i + 1);
      int index = letters.indexOf(letter);
      if (index < 0) {
        index = letters.length();
        letters.append(letter);
      }
      result.append((char) ('a' + index));
    }
    return result.toString();
  }

  private static void add(final Z[] counts, final int k, final Z value) {
    counts[k] = counts[k] == null ? value : counts[k].add(value);
  }

  private void extend() {
    ++mLength;
    final Map<String, Z[]> next = new HashMap<>();
    for (final Map.Entry<String, Z[]> entry : mCounts.entrySet()) {
      final String suffix = entry.getKey();
      final int distinct = suffix.chars().max().orElse('a' - 1) - 'a' + 1;
      for (int j = 0; j <= distinct; ++j) {
        final String word = suffix + (char) ('a' + j);
        if (!mForbidden.contains(word)) {
          final String tail = word.length() == mWidth ? normalize(word.substring(1)) : word;
          final Z[] counts = next.computeIfAbsent(tail, key -> new Z[mLength + 1]);
          final Z[] old = entry.getValue();
          for (int k = distinct; k < old.length; ++k) {
            if (old[k] != null) {
              if (j < distinct) {
                add(counts, k, old[k]);
              } else {
                // A letter absent from the suffix is either one of the
                // other old letters or the unique next new letter.
                if (k > distinct) {
                  add(counts, k, old[k].multiply(k - distinct));
                }
                add(counts, k + 1, old[k]);
              }
            }
          }
        }
      }
    }
    mCounts = next;
    if (mLength >= mWidth) {
      final Z[] sums = new Z[mLength + 1];
      Z total = Z.ZERO;
      for (int k = 0; k <= mLength; ++k) {
        for (final Z[] counts : next.values()) {
          if (counts[k] != null) {
            total = total.add(counts[k]);
          }
        }
        sums[k] = total;
      }
      mRows.add(sums);
    }
  }

  @Override
  public Z next() {
    if (!mTable || mN == mDiagonal) {
      ++mDiagonal;
      mN = mTable ? 0 : mDiagonal - 1;
    }
    ++mN;
    while (mRows.size() < mN) {
      extend();
    }
    final Z[] row = mRows.get(mN - 1);
    return row[Math.min(row.length - 1, (mTable ? mDiagonal + 1 - mN : mN) + 1)];
  }
}
