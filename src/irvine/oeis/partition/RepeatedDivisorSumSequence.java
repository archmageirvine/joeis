package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Integers expressible as a fixed number of possibly repeated divisors of themselves.
 * @author Gregory Morse
 */
public class RepeatedDivisorSumSequence extends Sequence1 {
  private final int mParts;
  private final int mStep;
  private final List<Z> mGenerators = new ArrayList<>();
  private Z mN;

  /**
   * Construct the sequence.
   * @param parts number of summands, at least two
   */
  protected RepeatedDivisorSumSequence(final int parts) {
    mParts = parts;
    // An even number of odd divisors cannot sum to an odd integer.
    mStep = (parts & 1) == 0 ? 2 : 1;
    mN = Z.valueOf(parts - mStep);
  }

  private static boolean containsSum(final Z[] divisors, final int last, final Z remaining, final int parts) {
    if (parts == 1) {
      return Arrays.binarySearch(divisors, 0, last + 1, remaining) >= 0;
    }
    if (remaining.compareTo(Z.valueOf(parts)) < 0) {
      return false;
    }
    final Z largest = remaining.subtract(parts - 1L);
    for (int k = last; k >= 0; --k) {
      final Z d = divisors[k];
      if (d.multiply(parts).compareTo(remaining) < 0) {
        break;
      }
      if (d.compareTo(largest) <= 0 && containsSum(divisors, k, remaining.subtract(d), parts - 1)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(mStep);
      // Scaling a divisor partition gives a divisor partition of any multiple.
      for (final Z d : mGenerators) {
        if (mN.mod(d).isZero()) {
          return mN;
        }
      }
      final Z[] divisors = Jaguar.factor(mN).divisorsSorted();
      if (containsSum(divisors, divisors.length - 2, mN, mParts)) {
        mGenerators.add(mN);
        return mN;
      }
    }
  }
}
