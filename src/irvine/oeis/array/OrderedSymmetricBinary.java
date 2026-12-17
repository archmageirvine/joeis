package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Symmetric binary matrices with rows in binary or reflected Gray code order.
 * @author Gregory Morse
 */
public class OrderedSymmetricBinary extends AbstractSequence {

  /** Restrictions on the entries or row weights. */
  public enum Rule {
    /** Upper bound on the row weight. */
    LIMIT,
    /** Prescribed row weight parity. */
    PARITY,
    /** Interior zero outside the border. */
    BORDER,
    /** Both diagonals zero. */
    DIAGONALS,
    /** No extra restrictions. */
    NONE
  }

  private final boolean mGray;
  private final boolean mStrict;
  private final Rule mRule;
  private final int mValue;
  private int mN;
  private final Map<String, Z> mMemo = new HashMap<>();

  /**
   * Construct the counter.
   * @param gray use reflected Gray code order
   * @param strict forbid equal rows
   * @param rule restriction
   * @param value weight limit, parity or border width
   */
  public OrderedSymmetricBinary(final boolean gray, final boolean strict, final Rule rule, final int value) {
    super(rule == Rule.BORDER ? 2 * value : 1);
    mGray = gray;
    mStrict = strict;
    mRule = rule;
    mValue = value;
    mN = getOffset() - 1;
  }

  private boolean zero(final int i, final int j) {
    return (mRule == Rule.DIAGONALS && (i == j || i + j == mN - 1))
      || (mRule == Rule.BORDER && i >= mValue && j < mN - mValue);
  }

  // Each char records the weight of the known prefix, whether that prefix
  // ties its predecessor, and (if needed) a bit of the preceding row.
  private Z count(final String state) {
    if (state.isEmpty()) {
      return Z.ONE;
    }
    final Z cached = mMemo.get(state);
    if (cached != null) {
      return cached;
    }
    final Z result = solve(state);
    mMemo.put(state, result);
    return result;
  }

  private Z solve(final String state) {
    final int n = state.length();
    int free = 0;
    for (int j = 0; j < n; ++j) {
      final int cell = state.charAt(j);
      if ((cell & 2) != 0 || (mRule == Rule.LIMIT && (cell >> 2) + n > mValue)) {
        return fill(state, new char[n], 0, state.charAt(0) >> 2, (state.charAt(0) & 2) != 0);
      }
      // Once all rows are distinguished, only the symmetric half is
      // free, with the diagonal determined in the parity case.
      for (int i = 0; i <= j; ++i) {
        if (!zero(mN - n + i, mN - n + j) && (i != j || mRule != Rule.PARITY)) {
          ++free;
        }
      }
    }
    return Z.ONE.shiftLeft(free);
  }

  private Z fill(final String state, final char[] row, final int j, final int weight, final boolean tied) {
    if (j == row.length) {
      if ((mStrict && tied) || (mRule == Rule.PARITY && (weight & 1) != mValue)) {
        return Z.ZERO;
      }
      final char[] next = new char[row.length - 1];
      for (int k = 1; k < row.length; ++k) {
        final boolean equal = (state.charAt(k) & 2) != 0 && row[k - 1] == row[k];
        final int w = (state.charAt(k) >> 2) + row[k];
        final int saved = mRule == Rule.LIMIT && w + next.length > mValue ? w
          : ((mGray && equal) || mRule == Rule.PARITY ? w & 1 : 0);
        next[k - 1] = (char) (4 * saved + (equal ? 2 : 0));
      }
      if (next.length > 0 && (next[0] & 2) != 0) {
        for (int k = 0; k < next.length; ++k) {
          next[k] |= row[k + 1];
        }
      }
      return count(new String(next));
    }
    final int i = mN - row.length;
    final int cell = state.charAt(j);
    final int prev = cell & 1;
    final int left = j == 0 ? prev : row[j - 1];
    // An isolated column with sufficient remaining capacity has no
    // effect on future comparisons once the new row is distinguished.
    final boolean independent = j > 1 && !tied && (cell & 2) == 0
      && (j + 1 == row.length || (state.charAt(j + 1) & 2) == 0)
      && ((state.charAt(1) & 2) == 0 || row[0] != row[1])
      && (mRule != Rule.LIMIT || (weight + row.length - j <= mValue && (cell >> 2) + row.length <= mValue));
    if (independent && mRule != Rule.PARITY && !zero(i, i + j)) {
      row[j] = 0;
      return fill(state, row, j + 1, weight, false).multiply2();
    }
    Z sum = Z.ZERO;
    for (int x = 0; x <= (zero(i, i + j) ? 0 : 1); ++x) {
      if (mRule == Rule.LIMIT && (weight + x > mValue || (cell >> 2) + x > mValue)) {
        continue;
      }
      // A shared prefix with odd parity reverses Gray code order.
      if (tied && x != prev && x == (mGray ? weight & 1 : 0)) {
        continue;
      }
      if ((cell & 2) != 0 && x != left && x == (mGray ? (cell >> 2) & 1 : 0)) {
        continue;
      }
      row[j] = (char) x;
      sum = sum.add(fill(state, row, j + 1, weight + x, tied && x == prev));
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    if (mRule == Rule.BORDER || mRule == Rule.DIAGONALS) {
      mMemo.clear();
    }
    final char[] initial = new char[mN];
    Arrays.fill(initial, 1, mN, (char) 2);
    return count(new String(initial));
  }
}
