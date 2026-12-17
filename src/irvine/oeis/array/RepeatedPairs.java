package irvine.oeis.array;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Arrays with restrictions on successive equal adjacent pairs in each line.
 * @author Gregory Morse
 */
public class RepeatedPairs extends AbstractSequence {

  /** Comparison of a repeated symbol with the preceding repeated symbol. */
  protected enum Rule {
    /** Equal. */
    SAME,
    /** Different. */
    DIFFERENT,
    /** Strictly increasing. */
    INCREASING,
    /** Weakly increasing. */
    WEAK,
    /** Cyclic successor. */
    NEXT,
    /** Not the cyclic successor. */
    OTHER;

    boolean accepts(final int a, final int b, final int q) {
      switch (this) {
        case SAME:
          return a == b;
        case DIFFERENT:
          return a != b;
        case INCREASING:
          return a < b;
        case WEAK:
          return a <= b;
        case NEXT:
          return (a + 1) % q == b;
        default:
          return (a + 1) % q != b;
      }
    }
  }

  private final int mWidth;
  private final int mColors;
  private final Rule mRow;
  private final Rule mColumn;
  private final Strip[] mStrips;
  private int mN = 0;

  /**
   * Construct a strip, transposing if necessary.
   * @param width strip width
   * @param colors number of colors, or zero for n + 1
   * @param row restriction across the strip
   * @param column restriction along the strip
   */
  protected RepeatedPairs(final int width, final int colors, final Rule row, final Rule column) {
    super(1);
    if (colors == 0 && (width > 2 || column == Rule.NEXT || column == Rule.OTHER)) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mStrips = new Strip[colors + 1];
    mColors = colors;
    mRow = row;
    mColumn = column;
  }

  // With at most two columns only vertical pairs matter. After the last pair
  // of color i, each possible final letter other than i has the same count.
  private Z words(final int q) {
    if (q == 1) {
      return mN < 3 || mColumn.accepts(0, 0, q) ? Z.ONE : Z.ZERO;
    }
    final int size = mColumn == Rule.SAME || mColumn == Rule.DIFFERENT ? 1 : q;
    final Z[] equal = new Z[size];
    final Z[] other = new Z[size];
    Arrays.fill(equal, Z.ZERO);
    Arrays.fill(other, Z.ZERO);
    Z distinct = Z.ONE;
    for (int n = 1; n < mN; ++n) {
      Z prefix = Z.ZERO;
      for (int i = 0; i < size; ++i) {
        final Z d = other[i];
        final Z e = equal[i];
        other[i] = e.add(d.multiply(q - 2));
        final Z change = mColumn == Rule.DIFFERENT ? d.multiply(q - 1) : prefix;
        equal[i] = distinct.add(change).add(d.multiply(q - 1));
        if (mColumn.accepts(i, i, q)) {
          equal[i] = equal[i].add(e);
        }
        prefix = prefix.add(d);
      }
      distinct = distinct.multiply(q - 1);
    }
    Z total = Z.ZERO;
    for (int i = 0; i < size; ++i) {
      total = total.add(equal[i]).add(other[i].multiply(q - 1));
    }
    return total.multiply(q / size).add(distinct.multiply(q));
  }

  // State = last letter + q * last repeated letter, using q for no pair yet.
  private static int[][] transitions(final int q, final Rule rule) {
    final int[][] t = new int[q * (q + 1)][q];
    for (int i = 0; i < t.length; ++i) {
      final int prev = i / q;
      for (int j = 0; j < q; ++j) {
        if (i % q != j) {
          t[i][j] = prev * q + j;
        } else {
          t[i][j] = prev == q || rule.accepts(prev, j, q) ? j * q + j : -1;
        }
      }
    }
    return t;
  }

  private final class Strip {
    private final int mQ;
    private final int[][] mAcross;
    private final int[][] mDown;
    private final int mPower;
    private Z[] mCounts = {Z.ONE};

    private Strip(final int q) {
      mQ = q;
      mAcross = transitions(q, mRow);
      mDown = transitions(q, mColumn);
      int power = 1;
      for (int j = 0; j < mWidth; ++j) {
        power = Math.multiplyExact(power, mDown.length);
      }
      mPower = power;
    }

    private Z advance() {
      final int radix = mDown.length;
      final int place = mPower / radix;
      for (int x = 0; x < mWidth; ++x) {
        final boolean last = x + 1 == mWidth;
        final Z[] next = new Z[last ? mPower : Math.multiplyExact(mPower, mAcross.length)];
        for (int i = 0; i < mCounts.length; ++i) {
          final Z count = mCounts[i];
          if (count != null) {
            // Rotate the column just processed to the back of the frontier.
            final int rest = i % mPower / radix;
            for (int j = 0; j < mQ; ++j) {
              final int v = mN == 1 ? mQ * mQ + j : mDown[i % radix][j];
              final int h = x == 0 ? mQ * mQ + j : mAcross[i / mPower][j];
              if (v >= 0 && h >= 0) {
                final int k = rest + v * place + (last ? 0 : h * mPower);
                next[k] = next[k] == null ? count : next[k].add(count);
              }
            }
          }
        }
        mCounts = next;
      }
      Z sum = Z.ZERO;
      for (final Z count : mCounts) {
        if (count != null) {
          sum = sum.add(count);
        }
      }
      return sum;
    }
  }

  private Z count(final int q) {
    if (mWidth <= 2 && mColumn != Rule.NEXT && mColumn != Rule.OTHER) {
      return words(q).pow(mWidth);
    }
    if (mStrips[q] == null) {
      mStrips[q] = new Strip(q);
    }
    return mStrips[q].advance();
  }

  @Override
  public Z next() {
    ++mN;
    final int q = mColors == 0 ? mN + 1 : mColors;
    if (mRow == Rule.SAME || mRow == Rule.DIFFERENT) {
      // Exactly one first-occurrence ordering per orbit. Remove colorings
      // using smaller alphabets before dividing by the permutation count.
      final Z[] onto = new Z[q + 1];
      Z sum = Z.ZERO;
      for (int j = 1; j <= q; ++j) {
        Z c = count(j);
        for (int i = 1; i < j; ++i) {
          c = c.subtract(Binomial.binomial(j, i).multiply(onto[i]));
        }
        onto[j] = c;
        sum = sum.add(c.divide(Functions.FACTORIAL.z(j)));
      }
      return sum;
    }
    final Z c = count(q);
    return mRow == Rule.NEXT || mRow == Rule.OTHER ? c.divide(q) : c;
  }
}
