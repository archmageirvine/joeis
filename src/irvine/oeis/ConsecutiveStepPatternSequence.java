package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Counts permutations by occurrences of prescribed consecutive up/down patterns.
 * @author Gregory Morse
 */
public class ConsecutiveStepPatternSequence extends AbstractSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(IntegerField.SINGLETON);

  private final int[][] mTransitions;
  private final int[][] mMarks;
  private final int mDegree;
  private final IntUnaryOperator mLastColumn;
  private List<List<Polynomial<Z>>> mRanks = new ArrayList<>();
  private Polynomial<Z> mCounts = RING.one();
  private int mSize = 1;
  private int mN;
  private int mColumn;

  /**
   * Count permutations with a fixed number of occurrences.
   * @param offset first permutation length
   * @param occurrences number of occurrences
   * @param patterns words in U (up) and D (down)
   */
  protected ConsecutiveStepPatternSequence(final int offset, final int occurrences, final String... patterns) {
    this(offset, occurrences, null, patterns);
  }

  /**
   * Count permutations by length and number of occurrences, read by rows.
   * @param lastColumn index of the last column of each row
   * @param patterns words in U (up) and D (down)
   */
  protected ConsecutiveStepPatternSequence(final IntUnaryOperator lastColumn, final String... patterns) {
    this(0, Integer.MAX_VALUE, lastColumn, patterns);
  }

  private ConsecutiveStepPatternSequence(final int offset, final int degree, final IntUnaryOperator lastColumn, final String... patterns) {
    super(offset);
    mN = offset;
    mDegree = degree;
    mLastColumn = lastColumn;
    final List<String> prefixes = new ArrayList<>();
    prefixes.add("");
    for (final String p : patterns) {
      for (int k = 1; k < p.length(); ++k) {
        final String prefix = p.substring(0, k);
        if (!prefixes.contains(prefix)) {
          prefixes.add(prefix);
        }
      }
    }
    mTransitions = new int[prefixes.size()][2];
    mMarks = new int[prefixes.size()][2];
    for (int state = 0; state < prefixes.size(); ++state) {
      mRanks.add(List.of(RING.one()));
      for (int direction = 0; direction < 2; ++direction) {
        final String word = prefixes.get(state) + (direction == 0 ? 'D' : 'U');
        for (int j = 1; j < prefixes.size(); ++j) {
          if (prefixes.get(j).length() > prefixes.get(mTransitions[state][direction]).length()
              && word.endsWith(prefixes.get(j))) {
            mTransitions[state][direction] = j;
          }
        }
        for (final String p : patterns) {
          if (word.endsWith(p)) {
            ++mMarks[state][direction];
          }
        }
      }
    }
  }

  private Polynomial<Z> mark(final Polynomial<Z> count, final int marks) {
    if (marks == 0) {
      return count;
    }
    if (marks > mDegree) {
      return RING.zero();
    }
    return count.truncate(mDegree - marks).shift(marks);
  }

  private void advance() {
    final List<List<Polynomial<Z>>> ranks = new ArrayList<>();
    mCounts = RING.zero();
    for (int s = 0; s < mTransitions.length; ++s) {
      final List<Polynomial<Z>> next = new ArrayList<>();
      final List<Polynomial<Z>> down = mRanks.get(mTransitions[s][0]);
      final List<Polynomial<Z>> up = mRanks.get(mTransitions[s][1]);
      Polynomial<Z> lower = RING.zero();
      Polynomial<Z> upper = RING.zero();
      for (final Polynomial<Z> count : up) {
        upper = RING.add(upper, count);
      }
      // Removing the first letter of rank r leaves the next letter at
      // rank < r for a descent, and rank >= r for an ascent.
      for (int r = 0; r <= mSize; ++r) {
        final Polynomial<Z> count = RING.add(mark(lower, mMarks[s][0]), mark(upper, mMarks[s][1]));
        next.add(count);
        if (s == 0) {
          mCounts = RING.add(mCounts, count);
        }
        if (r < mSize) {
          lower = RING.add(lower, down.get(r));
          upper = RING.subtract(upper, up.get(r));
        }
      }
      ranks.add(next);
    }
    mRanks = ranks;
    ++mSize;
  }

  @Override
  public Z next() {
    while (mSize < mN) {
      advance();
    }
    if (mLastColumn == null) {
      ++mN;
      return mCounts.coeff(mDegree);
    }
    final Z res = mCounts.coeff(mColumn);
    if (++mColumn > mLastColumn.applyAsInt(mN)) {
      ++mN;
      mColumn = 0;
    }
    return res;
  }
}
