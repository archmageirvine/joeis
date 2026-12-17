package irvine.oeis.base;

import java.util.Arrays;
import java.util.TreeSet;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Fixed points of sums of nonnegative digit weights, optionally multiplied
 * by the number or the sum of the digits. Enumerate multisets, not integers.
 * @author Gregory Morse
 */
public class DigitWeightFixedPoints extends FiniteSequence {

  protected enum Scale { NONE, LENGTH, SUM }

  /**
   * Construct the sequence.
   * @param base radix
   * @param weight contribution of a single digit
   */
  protected DigitWeightFixedPoints(final int base, final IntToLongFunction weight) {
    this(base, weight, Scale.NONE);
  }

  /**
   * Construct the sequence for weights and bounds fitting in a long.
   * @param base radix
   * @param weight contribution of a single digit
   * @param scale additional multiplier
   */
  protected DigitWeightFixedPoints(final int base, final IntToLongFunction weight, final Scale scale) {
    super(1, FINITE, new Z[0]);
    final long[] weights = new long[base];
    Arrays.setAll(weights, weight);
    final long max = Arrays.stream(weights).max().orElseThrow();
    final TreeSet<Z> solutions = new TreeSet<>();
    long lower = 1;
    // The upper bound grows at most quadratically; from length 3
    // onward the lower bound grows faster, even in base 2.
    for (int length = 1; ; ++length) {
      final long bound = Math.multiplyExact(Math.multiplyExact(max, length), multiplier(scale, length, (base - 1) * length));
      if (length >= 3 && lower > bound) {
        break;
      }
      search(solutions, weights, scale, length, length, 0, 0, 0);
      lower = Math.multiplyExact(lower, base);
    }
    for (final Z solution : solutions) {
      add(solution);
    }
  }

  /**
   * Fixed points for a single prescribed digit length.
   * @param weights contribution indexed by digit
   * @param length number of digits
   * @return fixed points in increasing order
   */
  public static TreeSet<Z> fixedLength(final long[] weights, final int length) {
    final TreeSet<Z> solutions = new TreeSet<>();
    search(solutions, weights, Scale.NONE, length, length, 0, 0, 0);
    return solutions;
  }

  private static int multiplier(final Scale scale, final int length, final int sum) {
    return scale == Scale.NONE ? 1 : scale == Scale.LENGTH ? length : sum;
  }

  private static void search(final TreeSet<Z> solutions, final long[] weights, final Scale scale, final int length, final int left, final int min, final long total, final int sum) {
    if (left > 0) {
      for (int d = min; d < weights.length; ++d) {
        search(solutions, weights, scale, length, left - 1, d, total + weights[d], sum + d);
      }
    } else {
      final long candidate = total * multiplier(scale, length, sum);
      if (scale == Scale.SUM && candidate == 0) {
        return;
      }
      long v = candidate;
      long check = 0;
      int digitSum = 0;
      for (int k = 0; k < length; ++k) {
        if (k > 0 && v == 0) {
          return;
        }
        final int d = (int) (v % weights.length);
        check += weights[d];
        digitSum += d;
        v /= weights.length;
      }
      if (v == 0 && check == total && (scale != Scale.SUM || digitSum == sum)) {
        solutions.add(Z.valueOf(candidate));
      }
    }
  }
}
