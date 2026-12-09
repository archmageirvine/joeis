package irvine.oeis.base;

import java.util.function.Predicate;

import irvine.math.z.Z;

/**
 * Positive integers whose binary run lengths satisfy a predicate.
 * @author Gregory Morse
 */
public class BinaryRunLengthFilter extends RunsBaseSequence {

  private final Predicate<int[]> mPredicate;

  /**
   * Construct the sequence.
   * @param predicate test on the run lengths, starting with the leading run of ones
   */
  protected BinaryRunLengthFilter(final Predicate<int[]> predicate) {
    super(1);
    mPredicate = predicate;
  }

  @Override
  public Z next() {
    do {
      mK = mK.add(1);
    } while (!mPredicate.test(getRunLengths(mK, 2)));
    return mK;
  }

  /**
   * Whether the selected digit has two runs of different lengths.
   * @param runs run lengths
   * @param digit the digit being tested
   * @return true for nonuniform runs of that digit
   */
  protected static boolean nonuniform(final int[] runs, final int digit) {
    final int first = 1 - digit;
    for (int k = first + 2; k < runs.length; k += 2) {
      if (runs[k] != runs[first]) {
        return true;
      }
    }
    return false;
  }

  /**
   * The longest run of the selected digit.
   * @param runs run lengths
   * @param digit the digit being tested
   * @return length, or zero when that digit is absent
   */
  protected static int longest(final int[] runs, final int digit) {
    int max = 0;
    for (int k = 1 - digit; k < runs.length; k += 2) {
      max = Math.max(max, runs[k]);
    }
    return max;
  }
}
