package irvine.oeis;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Counts words in which two given substrings occur equally often.
 * @author Gregory Morse
 */
public class EqualSubstringCount extends AbstractSequence {
  private final int[][] mNext;
  private final int[][] mDelta;
  private Z[][] mCounts;

  /**
   * Construct the sequence, counting overlapping occurrences.
   * @param offset first word length
   * @param alphabet distinct symbols allowed in the words
   * @param first first substring
   * @param second second substring
   */
  protected EqualSubstringCount(final int offset, final String alphabet, final String first, final String second) {
    super(offset);
    final Set<String> prefixes = new LinkedHashSet<>();
    for (final String s : new String[] {first, second}) {
      for (int j = 0; j < s.length(); ++j) {
        prefixes.add(s.substring(0, j));
      }
    }
    final List<String> states = new ArrayList<>(prefixes);
    mNext = new int[states.size()][alphabet.length()];
    mDelta = new int[states.size()][alphabet.length()];
    for (int st = 0; st < states.size(); ++st) {
      for (int d = 0; d < alphabet.length(); ++d) {
        final String word = states.get(st) + alphabet.charAt(d);
        mDelta[st][d] = (word.endsWith(first) ? 1 : 0) - (word.endsWith(second) ? 1 : 0);
        for (int t = 1; t < states.size(); ++t) {
          if (states.get(t).length() > states.get(mNext[st][d]).length() && word.endsWith(states.get(t))) {
            mNext[st][d] = t;
          }
        }
      }
    }
    mCounts = new Z[states.size()][1];
    mCounts[0][0] = Z.ONE;
    for (int n = 0; n < offset; ++n) {
      advance();
    }
  }

  private void advance() {
    // The column index is the difference of the two occurrence counts, shifted by the word length.
    final int width = mCounts[0].length;
    final Z[][] next = new Z[mNext.length][width + 2];
    for (int st = 0; st < mCounts.length; ++st) {
      for (int j = 0; j < width; ++j) {
        final Z count = mCounts[st][j];
        if (count != null) {
          for (int d = 0; d < mNext[st].length; ++d) {
            final Z[] row = next[mNext[st][d]];
            final int k = j + 1 + mDelta[st][d];
            row[k] = row[k] == null ? count : row[k].add(count);
          }
        }
      }
    }
    mCounts = next;
  }

  /**
   * Count words in which the first substring occurs more often than the second.
   * @return count for the current length
   */
  protected Z nextGreater() {
    final int zero = mCounts[0].length / 2;
    Z total = Z.ZERO;
    for (final Z[] row : mCounts) {
      for (int k = zero + 1; k < row.length; ++k) {
        if (row[k] != null) {
          total = total.add(row[k]);
        }
      }
    }
    advance();
    return total;
  }

  @Override
  public Z next() {
    final int zero = mCounts[0].length / 2;
    Z total = Z.ZERO;
    for (final Z[] row : mCounts) {
      if (row[zero] != null) {
        total = total.add(row[zero]);
      }
    }
    advance();
    return total;
  }
}
