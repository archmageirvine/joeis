package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Binary expansions whose selected positions have an integer geometric mean.
 * @author Gregory Morse
 */
public class IntegerBinaryIndexMean extends Sequence1 {

  private final boolean mReverse;
  private final boolean mArithmetic;
  private int mWidth = 0;
  private List<Z> mValues = Collections.emptyList();
  private int mPosition = 0;

  /**
   * Construct the sequence.
   * @param reverse number positions from the most significant end
   * @param arithmetic also require an integral arithmetic mean
   */
  protected IntegerBinaryIndexMean(final boolean reverse, final boolean arithmetic) {
    mReverse = reverse;
    mArithmetic = arithmetic;
  }

  private int bit(final int position) {
    return mReverse ? mWidth - position : position - 1;
  }

  private void collect(final int[] eligible, final int[][] powers, final int i, final int count,
                       final int[] selected, final int[] exponents, final long sum) {
    if (count == selected.length) {
      if (mArithmetic && sum % count != 0) {
        return;
      }
      for (final int e : exponents) {
        if (e % count != 0) {
          return;
        }
      }
      Z value = Z.ZERO;
      for (final int p : selected) {
        value = value.setBit(bit(p));
      }
      mValues.add(value);
      return;
    }
    for (int j = i; j <= eligible.length - (selected.length - count); ++j) {
      final int p = eligible[j];
      selected[count] = p;
      for (int k = 0; k < exponents.length; ++k) {
        exponents[k] += powers[p][k];
      }
      collect(eligible, powers, j + 1, count + 1, selected, exponents, sum + p);
      for (int k = 0; k < exponents.length; ++k) {
        exponents[k] -= powers[p][k];
      }
    }
  }

  private int[] eligible(final int size, final int[][] powers, final int root) {
    final boolean[] keep = new boolean[mWidth + 1];
    Arrays.fill(keep, true);
    int total = mWidth;
    boolean changed;
    do {
      final int[] possible = new int[powers[root].length];
      for (int j = 1; j <= mWidth; ++j) {
        if (keep[j]) {
          for (int k = 0; k < possible.length; ++k) {
            possible[k] += powers[j][k];
          }
        }
      }
      changed = false;
      for (int j = 1; j <= mWidth; ++j) {
        if (keep[j]) {
          for (int k = 0; k < possible.length; ++k) {
            if (powers[j][k] > 0 && possible[k] < size) {
              keep[j] = false;
              changed = true;
              --total;
              break;
            }
          }
        }
      }
      if (!keep[root] || total < size) {
        return new int[0];
      }
    } while (changed);
    final int[] result = new int[total - 1];
    int k = 0;
    for (int j = 1; j <= mWidth; ++j) {
      if (keep[j] && j != root) {
        result[k++] = j;
      }
    }
    return result;
  }

  private void advance() {
    ++mWidth;
    final int root = mReverse ? 1 : mWidth;
    final int n = Functions.PRIME_PI.i(mWidth);
    final int[][] powers = new int[mWidth + 1][n];
    for (int k = 0; k < n; ++k) {
      final int p = Functions.PRIME.i(k + 1);
      for (int j = p; j <= mWidth; j += p) {
        for (int t = j; t % p == 0; t /= p) {
          ++powers[j][k];
        }
      }
    }
    mValues = new ArrayList<>();
    mValues.add(Z.ONE.shiftLeft(bit(root)));
    // At cardinality k a prime's exponent in the product must be divisible by k.
    // If even selecting every remaining multiple cannot reach k, none may occur.
    for (int k = 2; k <= mWidth; ++k) {
      final int[] possible = eligible(k, powers, root);
      if (possible.length >= k - 1) {
        final int[] selected = new int[k];
        selected[0] = root;
        collect(possible, powers, 0, 1, selected, powers[root].clone(), root);
      }
    }
    Collections.sort(mValues);
    mPosition = 0;
  }

  @Override
  public Z next() {
    if (mPosition == mValues.size()) {
      advance();
    }
    return mValues.get(mPosition++);
  }
}
