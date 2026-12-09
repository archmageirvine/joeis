package irvine.oeis.base;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Apply a statistic to the alternating run lengths of a binary expansion.
 * @author Gregory Morse
 */
public class BinaryRunLengthStatistic extends RunsBaseSequence {

  private final Z mZero;
  private final Function<int[], Z> mStatistic;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param zero value at zero when zero is in the domain
   * @param statistic applied to the runs of a positive integer, most significant first
   */
  protected BinaryRunLengthStatistic(final int offset, final Z zero, final Function<int[], Z> statistic) {
    super(offset);
    mZero = zero;
    mStatistic = statistic;
  }

  @Override
  public Z next() {
    mK = mK.add(1);
    return mK.isZero() ? mZero : mStatistic.apply(getRunLengths(mK, 2));
  }

  /**
   * Shortest positive run of a selected digit, or zero when absent.
   * @param runs binary run lengths
   * @param digit selected digit
   * @return the minimum run length
   */
  public static int shortest(final int[] runs, final int digit) {
    final int start = 1 - digit;
    if (runs.length <= start) {
      return 0;
    }
    int min = runs[start];
    for (int k = start + 2; k < runs.length; k += 2) {
      min = Math.min(min, runs[k]);
    }
    return min;
  }

  /**
   * Test whether a selected digit has pairwise distinct run lengths.
   * @param runs binary run lengths
   * @param digit selected digit
   * @return whether the run lengths are distinct
   */
  public static boolean distinct(final int[] runs, final int digit) {
    final Set<Integer> lengths = new HashSet<>();
    for (int k = 1 - digit; k < runs.length; k += 2) {
      if (!lengths.add(runs[k])) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether the two digits have a common run length.
   * @param runs binary run lengths
   * @return whether any two opposite-digit runs have equal length
   */
  public static boolean sharedLength(final int[] runs) {
    final Set<Integer> lengths = new HashSet<>();
    for (int k = 0; k < runs.length; k += 2) {
      lengths.add(runs[k]);
    }
    for (int k = 1; k < runs.length; k += 2) {
      if (lengths.contains(runs[k])) {
        return true;
      }
    }
    return false;
  }

  /**
   * Test whether all runs of a selected digit have prime lengths.
   * @param runs binary run lengths
   * @param digit selected digit
   * @return whether the run lengths are prime
   */
  public static boolean primeLengths(final int[] runs, final int digit) {
    for (int k = 1 - digit; k < runs.length; k += 2) {
      if (!Z.valueOf(runs[k]).isPrime()) {
        return false;
      }
    }
    return true;
  }
}
