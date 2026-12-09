package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.z.Z;

/**
 * Ranks in the standard order of integer compositions satisfying a predicate.
 * @author Gregory Morse
 */
public class CompositionRankFilter extends AbstractSequence {
  private final Predicate<int[]> mPredicate;
  private Z mRank = Z.NEG_ONE;

  /**
   * Select ranks by a property of the corresponding compositions.
   * @param offset sequence offset
   * @param predicate test on the parts of a composition
   */
  protected CompositionRankFilter(final int offset, final Predicate<int[]> predicate) {
    super(offset);
    mPredicate = predicate;
  }

  static int[] composition(final Z rank) {
    final int[] parts = new int[rank.bitCount()];
    int part = -1;
    for (int k = rank.bitLength() - 1; k >= 0; --k) {
      if (rank.testBit(k)) {
        ++part;
      }
      ++parts[part];
    }
    return parts;
  }

  /**
   * Test for a subsequence with the same relative order, including ties, as the pattern.
   * @param parts composition parts
   * @param pattern pattern parts
   * @return whether the pattern occurs
   */
  protected static boolean containsPattern(final int[] parts, final int... pattern) {
    return matches(parts, pattern, 0, 0, new int[pattern.length]);
  }

  private static boolean matches(final int[] parts, final int[] pattern, final int from,
                                 final int used, final int[] selected) {
    if (used == pattern.length) {
      return true;
    }
    outer:
    for (int k = from; k <= parts.length - (pattern.length - used); ++k) {
      for (int j = 0; j < used; ++j) {
        if (Integer.compare(parts[k], selected[j]) != Integer.compare(pattern[used], pattern[j])) {
          continue outer;
        }
      }
      selected[used] = parts[k];
      if (matches(parts, pattern, k + 1, used + 1, selected)) {
        return true;
      }
    }
    return false;
  }

  /**
   * Test whether no adjacent parts are equal.
   * @param parts composition parts
   * @return whether adjacent parts are unequal
   */
  protected static boolean isAntiRun(final int[] parts) {
    for (int k = 1; k < parts.length; ++k) {
      if (parts[k - 1] == parts[k]) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      mRank = mRank.add(1);
    } while (!mPredicate.test(composition(mRank)));
    return mRank;
  }
}
