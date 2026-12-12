package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts words by overlapping occurrences of marked patterns, with optional avoidance.
 * @author Gregory Morse
 */
public class WordPatternOccurrenceTriangle extends AbstractSequence {

  private final int[][] mTransition;
  private final int[][] mMark;
  private final IntUnaryOperator mLastColumn;
  private final IntPredicate mMarkedPosition;
  private Z[][] mCounts;
  private Z[] mRow;
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param firstLength length of words in the first row
   * @param alphabet size of the digit alphabet
   * @param lastColumn inclusive upper column bound
   * @param forbidden pattern to avoid, or the empty string
   * @param marked patterns whose occurrences are counted
   */
  protected WordPatternOccurrenceTriangle(final int offset, final int firstLength, final int alphabet,
                                           final IntUnaryOperator lastColumn, final String forbidden,
                                           final String... marked) {
    this(offset, firstLength, alphabet, lastColumn, n -> true, "", forbidden, marked);
  }

  /**
   * Construct the triangle with an initial context and marked positions.
   * @param offset sequence offset
   * @param firstLength length of words in the first row
   * @param alphabet size of the digit alphabet
   * @param lastColumn inclusive upper column bound
   * @param markedPosition whether to count a match ending at this one-based position
   * @param initial initial context, which may contain a sentinel outside the alphabet
   * @param forbidden pattern to avoid, or the empty string
   * @param marked patterns whose occurrences are counted
   */
  protected WordPatternOccurrenceTriangle(final int offset, final int firstLength, final int alphabet,
                                           final IntUnaryOperator lastColumn, final IntPredicate markedPosition,
                                           final String initial, final String forbidden, final String... marked) {
    super(offset);
    mLastColumn = lastColumn;
    mMarkedPosition = markedPosition;
    final Set<String> prefixes = new LinkedHashSet<>();
    prefixes.add("");
    addPrefixes(prefixes, forbidden);
    for (final String pat : marked) {
      addPrefixes(prefixes, pat);
    }
    final List<String> states = new ArrayList<>(prefixes);
    states.sort(Comparator.comparingInt(String::length).reversed());
    mTransition = new int[states.size()][alphabet];
    mMark = new int[states.size()][alphabet];
    for (int s = 0; s < states.size(); ++s) {
      for (int d = 0; d < alphabet; ++d) {
        final String word = states.get(s) + (char) ('0' + d);
        mTransition[s][d] = !forbidden.isEmpty() && word.endsWith(forbidden) ? -1 : suffix(states, word);
        for (final String pat : marked) {
          if (word.endsWith(pat)) {
            mMark[s][d] = 1;
            break;
          }
        }
      }
    }
    mCounts = new Z[states.size()][1];
    mCounts[suffix(states, initial)][0] = Z.ONE;
    while (mN < firstLength) {
      advance();
    }
    mRow = row();
  }

  private static void addPrefixes(final Set<String> prefixes, final String pattern) {
    for (int k = 1; k < pattern.length(); ++k) {
      prefixes.add(pattern.substring(0, k));
    }
  }

  private static int suffix(final List<String> states, final String word) {
    int k = 0;
    while (!word.endsWith(states.get(k))) {
      ++k;
    }
    return k;
  }

  private void advance() {
    final Z[][] next = new Z[mCounts.length][++mN + 1];
    final boolean mark = mMarkedPosition.test(mN);
    for (int s = 0; s < mCounts.length; ++s) {
      for (int d = 0; d < mTransition[s].length; ++d) {
        final int target = mTransition[s][d];
        if (target >= 0) {
          final int shift = mark ? mMark[s][d] : 0;
          for (int k = 0; k < mN; ++k) {
            final Z count = mCounts[s][k];
            if (count != null) {
              final Z prev = next[target][k + shift];
              next[target][k + shift] = prev == null ? count : prev.add(count);
            }
          }
        }
      }
    }
    mCounts = next;
  }

  private Z[] row() {
    final Z[] counts = new Z[mLastColumn.applyAsInt(mN) + 1];
    Arrays.fill(counts, Z.ZERO);
    for (final Z[] state : mCounts) {
      for (int k = 0; k < state.length; ++k) {
        if (state[k] != null) {
          if (k >= counts.length) {
            throw new IllegalStateException("Nonzero coefficient beyond the row bound");
          }
          counts[k] = counts[k].add(state[k]);
        }
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      advance();
      mRow = row();
      mK = 0;
    }
    return mRow[mK++];
  }
}
