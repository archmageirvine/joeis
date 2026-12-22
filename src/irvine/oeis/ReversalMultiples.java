package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;

/**
 * Nonpalindromic multiples of their digit reversals, without dropping any digits.
 * @author Gregory Morse
 */
public class ReversalMultiples extends Sequence1 {
  private final int mBase;
  private int mDigits = 1;
  private Iterator<Z> mValues = Collections.emptyIterator();

  /**
   * Construct the sequence.
   * @param base base used for digit reversal
   */
  protected ReversalMultiples(final int base) {
    mBase = base;
  }

  private int middle(final int multiple, final int lowCarry, final int highCarry) {
    final int product = mBase * highCarry - lowCarry;
    if (product < 0 || product % (multiple - 1) != 0) {
      return -1;
    }
    final int digit = product / (multiple - 1);
    return digit < mBase ? digit : -1;
  }

  private boolean[][] feasible(final int multiple) {
    final boolean[][] good = new boolean[mDigits + 1][multiple * multiple];
    for (int low = 0; low < multiple; ++low) {
      good[0][low * multiple + low] = true;
      for (int high = 0; high < multiple; ++high) {
        good[1][low * multiple + high] = middle(multiple, low, high) >= 0;
      }
    }
    for (int n = 2; n <= mDigits; ++n) {
      for (int low = 0; low < multiple; ++low) {
        for (int high = 0; high < multiple; ++high) {
          for (int a = 0; a < mBase; ++a) {
            final int t = multiple * a + low;
            final int inner = a + mBase * high - multiple * (t % mBase);
            if (inner >= 0 && inner < multiple && good[n - 2][(t / mBase) * multiple + inner]) {
              good[n][low * multiple + high] = true;
              break;
            }
          }
        }
      }
    }
    return good;
  }

  private void generate(final int[] digits, final int multiple, final int position, final int lowCarry,
                        final int highCarry, final boolean[][] good, final List<Z> values) {
    final int remaining = digits.length - 2 * position;
    if (remaining <= 1) {
      if (remaining == 1) {
        digits[position] = middle(multiple, lowCarry, highCarry);
      }
      Z n = Z.ZERO;
      for (final int digit : digits) {
        n = n.multiply(mBase).add(digit);
      }
      values.add(n);
      return;
    }
    // Multiplying the reversal determines the low digit from the high
    // digit, and determines the two inward carries at the same time.
    for (int a = position == 0 ? 1 : 0; a < mBase; ++a) {
      final int t = multiple * a + lowCarry;
      final int b = t % mBase;
      final int inner = a + mBase * highCarry - multiple * b;
      if ((position != 0 || b != 0) && inner >= 0 && inner < multiple
        && good[remaining - 2][(t / mBase) * multiple + inner]) {
        digits[position] = a;
        digits[digits.length - 1 - position] = b;
        generate(digits, multiple, position + 1, t / mBase, inner, good, values);
      }
    }
  }

  @Override
  public Z next() {
    while (!mValues.hasNext()) {
      final int[] digits = new int[++mDigits];
      final List<Z> values = new ArrayList<>();
      for (int multiple = 2; multiple < mBase; ++multiple) {
        generate(digits, multiple, 0, 0, 0, feasible(multiple), values);
      }
      Collections.sort(values);
      mValues = values.iterator();
    }
    return mValues.next();
  }
}
