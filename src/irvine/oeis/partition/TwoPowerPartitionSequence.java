package irvine.oeis.partition;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sums of two prescribed multisets of nonnegative perfect powers.
 * @author Gregory Morse
 */
public class TwoPowerPartitionSequence extends Sequence0 {
  private final PowerCount mFirst;
  private final PowerCount mSecond;
  private final int mFirstCount;
  private final int mSecondCount;
  private int mN = -1;

  private static final class PowerCount extends MemoryFunctionInt3<Z> {
    private final int mPower;

    PowerCount(final int power) {
      mPower = power;
    }

    @Override
    protected Z compute(final int remain, final int length, final int min) {
      if (length == 0) {
        return remain == 0 ? Z.ONE : Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int b = min; ; ++b) {
        final Z value = Z.valueOf(b).pow(mPower);
        if (value.multiply(length).compareTo(remain) > 0) {
          break;
        }
        total = total.add(get(remain - value.intValueExact(), length - 1, b));
      }
      return total;
    }
  }

  /**
   * Give the power and length for each multiset.
   * @param firstPower exponent of the first power
   * @param firstCount number of first powers
   * @param secondPower exponent of the second power
   * @param secondCount number of second powers
   */
  protected TwoPowerPartitionSequence(final int firstPower, final int firstCount, final int secondPower,
                                      final int secondCount) {
    mFirst = new PowerCount(firstPower);
    mSecond = new PowerCount(secondPower);
    mFirstCount = firstCount;
    mSecondCount = secondCount;
  }

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      total = total.add(mFirst.get(k, mFirstCount, 0).multiply(mSecond.get(mN - k, mSecondCount, 0)));
    }
    return total;
  }
}
