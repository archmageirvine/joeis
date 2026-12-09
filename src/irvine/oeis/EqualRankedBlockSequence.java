package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntConsumer;

import irvine.math.z.Z;

/**
 * Counts strips in which a linear statistic of the four sorted entries
 * has the same value in every 2 by 2 block.
 * @author Gregory Morse
 */
public class EqualRankedBlockSequence extends AbstractSequence {

  private final int mWidth;
  private final int mAlphabet;
  private final long[][] mOptions;
  private Strip[] mStrips = null;
  private int mN = 0;

  /**
   * Construct the sequence, starting with a strip of height two.
   * @param width strip width
   * @param alphabet number of nonnegative values
   * @param minimum coefficient of the minimum
   * @param lower coefficient of the lower median
   * @param upper coefficient of the upper median
   * @param maximum coefficient of the maximum
   */
  public EqualRankedBlockSequence(final int width, final int alphabet,
                                  final int minimum, final int lower, final int upper, final int maximum) {
    super(1);
    if (width < 2 || alphabet < 1 || alphabet > Long.SIZE) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mAlphabet = alphabet;
    final int[] coefficients = {minimum, lower, upper, maximum};
    final int low = (alphabet - 1) * Arrays.stream(coefficients).filter(v -> v < 0).sum();
    final int high = (alphabet - 1) * Arrays.stream(coefficients).filter(v -> v > 0).sum();
    mOptions = new long[high - low + 1][alphabet * alphabet * alphabet];
    final int[] block = new int[4];
    for (int a = 0; a < alphabet; ++a) {
      for (int b = 0; b < alphabet; ++b) {
        for (int c = 0; c < alphabet; ++c) {
          for (int d = 0; d < alphabet; ++d) {
            block[0] = a;
            block[1] = b;
            block[2] = c;
            block[3] = d;
            mOptions[score(block, coefficients) - low][pair(a, b, c)] |= 1L << d;
          }
        }
      }
    }
  }

  static int score(final int[] block, final int[] coefficients) {
    Arrays.sort(block);
    int total = 0;
    for (int k = 0; k < block.length; ++k) {
      total += block[k] * coefficients[k];
    }
    return total;
  }

  private int pair(final int a, final int b, final int c) {
    return (a * mAlphabet + b) * mAlphabet + c;
  }

  private void adjacentRows(final int[] top, final int col, final int previous, final int row,
                            final long[] allowed, final IntConsumer dest) {
    if (col == mWidth) {
      dest.accept(row);
    } else {
      long choices = allowed[pair(top[col - 1], top[col], previous)];
      while (choices != 0) {
        final int cell = Long.numberOfTrailingZeros(choices);
        choices &= choices - 1;
        adjacentRows(top, col + 1, cell, row * mAlphabet + cell, allowed, dest);
      }
    }
  }

  private void decode(int row, final int[] digits) {
    for (int k = digits.length - 1; k >= 0; --k, row /= mAlphabet) {
      digits[k] = row % mAlphabet;
    }
  }

  private int[] pairClasses(final long[] allowed) {
    final Map<List<Long>, Integer> labels = new HashMap<>();
    final int[] result = new int[mAlphabet * mAlphabet];
    for (int a = 0; a < mAlphabet; ++a) {
      for (int b = 0; b < mAlphabet; ++b) {
        final List<Long> masks = new ArrayList<>(mAlphabet);
        boolean occurs = false;
        for (int c = 0; c < mAlphabet; ++c) {
          final long mask = allowed[pair(a, b, c)];
          masks.add(mask);
          occurs |= mask != 0;
        }
        if (occurs) {
          result[a * mAlphabet + b] = labels.computeIfAbsent(masks, k -> labels.size() + 1);
        }
      }
    }
    return result;
  }

  private long profile(final int[] row, final int[] classes, final int base) {
    long forward = 0;
    long reverse = 0;
    for (int k = 1; k < mWidth; ++k) {
      final int c = classes[row[k - 1] * mAlphabet + row[k]];
      if (c == 0) {
        return -1;
      }
      forward = forward * base + c;
      final int r = mWidth - k;
      reverse = reverse * base + classes[row[r - 1] * mAlphabet + row[r]];
    }
    return Math.min(forward, reverse);
  }

  private final class Strip {
    private final int[][] mEdges;
    private final int[][] mWeights;
    private final int[] mRows;
    private Z[] mCount;

    private Strip(final int rows, final long[] allowed) {
      final int[] classes = pairClasses(allowed);
      final int base = Arrays.stream(classes).max().orElse(0) + 1;
      final Map<Long, Integer> profiles = new HashMap<>();
      final int[] representatives = new int[rows];
      final int[] multiplicities = new int[rows];
      final int[] group = new int[rows];
      Arrays.fill(group, -1);
      final int[] top = new int[mWidth];
      for (int row = 0; row < rows; ++row) {
        decode(row, top);
        final long profile = profile(top, classes, base);
        if (profile >= 0) {
          final int next = profiles.size();
          final int g = profiles.computeIfAbsent(profile, p -> next);
          if (g == next) {
            representatives[g] = row;
          }
          group[row] = g;
          ++multiplicities[g];
        }
      }
      // Members of a profile have identical legal successors up to
      // reflection. Store the number of edges to each successor profile.
      final int n = profiles.size();
      mEdges = new int[n][];
      mWeights = new int[n][];
      mRows = Arrays.copyOf(multiplicities, n);
      mCount = new Z[n];
      final int[] weights = new int[n];
      final int[] touched = new int[n];
      for (int g = 0; g < n; ++g) {
        decode(representatives[g], top);
        final int[] used = {0};
        final IntConsumer edge = row -> {
          final int h = group[row];
          if (weights[h]++ == 0) {
            touched[used[0]++] = h;
          }
        };
        for (int cell = 0; cell < mAlphabet; ++cell) {
          adjacentRows(top, 1, cell, cell, allowed, edge);
        }
        mEdges[g] = Arrays.copyOf(touched, used[0]);
        mWeights[g] = new int[used[0]];
        int degree = 0;
        for (int k = 0; k < used[0]; ++k) {
          final int h = touched[k];
          mWeights[g][k] = weights[h];
          degree += weights[h];
          weights[h] = 0;
        }
        mCount[g] = Z.valueOf(degree);
      }
    }

    private Z total(final boolean advance) {
      final Z[] counts = advance ? new Z[mCount.length] : mCount;
      Z total = Z.ZERO;
      for (int row = 0; row < counts.length; ++row) {
        if (advance) {
          Z sum = Z.ZERO;
          for (int k = 0; k < mEdges[row].length; ++k) {
            final Z value = mCount[mEdges[row][k]];
            final int weight = mWeights[row][k];
            sum = sum.add(weight == 1 ? value : value.multiply(weight));
          }
          counts[row] = sum;
        }
        total = total.add(mRows[row] == 1 ? counts[row] : counts[row].multiply(mRows[row]));
      }
      mCount = counts;
      return total;
    }
  }

  @Override
  public Z next() {
    if (mAlphabet == 1) {
      return Z.ONE;
    }
    if (mStrips == null) {
      final int rows = Z.valueOf(mAlphabet).pow(mWidth).intValueExact();
      mStrips = new Strip[mOptions.length];
      for (int score = 0; score < mOptions.length; ++score) {
        mStrips[score] = new Strip(rows, mOptions[score]);
      }
    }
    Z total = Z.ZERO;
    for (final Strip strip : mStrips) {
      total = total.add(strip.total(mN != 0));
    }
    ++mN;
    return total;
  }
}
