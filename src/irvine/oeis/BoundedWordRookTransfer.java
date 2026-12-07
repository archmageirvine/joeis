package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Coefficients of the bounded-word rational generating function by a rook transfer.
 * @author Gregory Morse
 */
final class BoundedWordRookTransfer {
  private static final class Choice {
    private final long mColumns;
    private final long mMultiplicity;

    private Choice(final long columns, final long multiplicity) {
      mColumns = columns;
      mMultiplicity = multiplicity;
    }
  }

  private final class RowChoices {
    private final List<Choice> mAll = new ArrayList<>();
    private final List<List<Choice>> mFirst = new ArrayList<>();

    private RowChoices(final int row, final int width) {
      for (int k = 0; k <= row; ++k) {
        mFirst.add(new ArrayList<>());
      }
      add(0, width, row, 0, 1);
    }

    private void add(final int col, final int width, final int left, final long packed, final long mult) {
      if (col + 1 == width) {
        final Choice choice = new Choice(packed | ((long) left << (col * mBits)), mult);
        mAll.add(choice);
        mFirst.get(digit(choice.mColumns, 0)).add(choice);
      } else {
        for (int k = 0; k <= left; ++k) {
          add(col + 1, width, left - k, packed | ((long) k << (col * mBits)), mult * mChoose[left][k]);
        }
      }
    }
  }

  private final int mLetters;
  private final int mCopies;
  private final int mStep;
  private final int mBits;
  private final long mField;
  private final long mHigh;
  private final long[][] mChoose;
  private final Map<Integer, RowChoices> mRows = new HashMap<>();

  private BoundedWordRookTransfer(final int letters, final int copies, final int step) {
    mLetters = letters;
    mCopies = copies;
    mStep = step;
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(2 * copies) + 1;
    mHigh = 1L << (mBits - 1);
    mField = 2 * mHigh - 1;
    mChoose = new long[copies + 1][copies + 1];
    for (int k = 0; k <= copies; ++k) {
      for (int j = 0; j <= k; ++j) {
        mChoose[k][j] = Functions.BINOMIAL.l(k, j);
      }
    }
  }

  private int digit(final long packed, final int col) {
    return (int) (packed >>> (col * mBits) & mField);
  }

  private Z reciprocal(final int mask) {
    final int[] need = new int[mLetters];
    long cap = 0;
    long high = 0;
    for (int j = 0; j < mLetters; ++j) {
      need[j] = mCopies - ((mask >>> j) & 1);
      high |= mHigh << (j * mBits);
      cap |= (mHigh + need[j]) << (j * mBits);
    }
    Map<Long, Z> states = new HashMap<>();
    states.put(0L, Z.ONE);
    for (int i = 0; i + 1 < mLetters; ++i) {
      final int left = Math.max(0, i - mStep);
      final int width = Math.min(mLetters - 1, i + mStep) - left + 1;
      final int row = need[i];
      final RowChoices choices = mRows.computeIfAbsent(row * (mLetters + 1) + width, k -> new RowChoices(row, width));
      final int shift = left * mBits;
      final long keep = i < mStep ? -1L : ~(mField << shift);
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> entry : states.entrySet()) {
        final long key = entry.getKey();
        final Z value = entry.getValue();
        final int first = need[left] - digit(key, left);
        if (i >= mStep && first > row) {
          continue;
        }
        final List<Choice> allowed = i < mStep ? choices.mAll : choices.mFirst.get(first);
        for (final Choice choice : allowed) {
          final long used = key + (choice.mColumns << shift);
          if (((cap - used) & high) == high) {
            next.merge(used & keep, value.multiply(choice.mMultiplicity), Z::add);
          }
        }
      }
      states = next;
    }
    Z result = Z.ZERO;
    for (final Map.Entry<Long, Z> entry : states.entrySet()) {
      int left = need[mLetters - 1];
      long mult = 1;
      for (int j = mLetters - 1 - mStep; j < mLetters && left >= 0; ++j) {
        final int k = need[j] - digit(entry.getKey(), j);
        if (k > left) {
          left = -1;
        } else {
          mult *= mChoose[left][k];
          left -= k;
        }
      }
      if (left == 0) {
        result = result.add(entry.getValue().multiply(mult));
      }
    }
    return result;
  }

  static int minor(final int rows, final int columns, final int step, final boolean allowed) {
    if (rows == 0) {
      return 1;
    }
    final int row = Integer.numberOfTrailingZeros(rows);
    int total = 0;
    int sign = 1;
    for (int cols = columns; cols != 0; cols &= cols - 1) {
      final int col = Integer.numberOfTrailingZeros(cols);
      if ((Math.abs(row - col) <= step) == allowed) {
        total += sign * minor(rows & (rows - 1), columns ^ (1 << col), step, allowed);
      }
      sign = -sign;
    }
    return total;
  }

  private Z count() {
    Z total = Z.ZERO;
    for (int mask = 0; mask < 1 << mLetters; ++mask) {
      final int mirror = Integer.reverse(mask) >>> (Integer.SIZE - mLetters);
      if (mirror >= mask) {
        final int coeff = minor(mask, mask, mStep, false) * (mirror == mask ? 1 : 2);
        if (coeff != 0) {
          total = total.add(reciprocal(mask).multiply(coeff));
        }
      }
    }
    return total;
  }

  static Z count(final int letters, final int copies, final int step) {
    return copies == 0 ? Z.ONE : new BoundedWordRookTransfer(letters, copies, step).count();
  }
}
