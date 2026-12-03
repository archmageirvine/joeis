package irvine.factor.util;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.util.array.DynamicIntArray;

/**
 * Count squarefree integers in inclusive intervals by Moebius inversion.
 * @author Gregory Morse
 */
public final class SquarefreeIntervalCounter {

  private final DynamicIntArray mMobius = new DynamicIntArray();
  private long mComputed = 0;

  /**
   * Count squarefree positive integers in an inclusive interval.
   * @param lower first candidate, positive
   * @param upper last candidate
   * @return the number of squarefree integers in the interval
   */
  public Z count(final Z lower, final Z upper) {
    if (upper.compareTo(lower) < 0) {
      return Z.ZERO;
    }
    final Z before = lower.subtract(1);
    // Each square divisor contributes mu(d) times the number of its
    // multiples in the interval. Use word division on small endpoints.
    if (upper.bitLength() <= 62) {
      final long hi = upper.longValueExact();
      final long lo = before.longValueExact();
      final long root = Functions.SQRT.l(hi);
      while (mComputed < root) {
        ++mComputed;
        mMobius.set((int) mComputed, Functions.MOBIUS.i(mComputed));
      }
      long sum = 0;
      for (long d = 1; d <= root; ++d) {
        final int mu = mMobius.get((int) d);
        if (mu != 0) {
          final long square = d * d;
          sum += mu * (hi / square - lo / square);
        }
      }
      return Z.valueOf(sum);
    }
    Z sum = Z.ZERO;
    for (Z d = Z.ONE; d.square().compareTo(upper) <= 0; d = d.add(1)) {
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        final Z square = d.square();
        sum = sum.add(upper.divide(square).subtract(before.divide(square)).multiply(mu));
      }
    }
    return sum;
  }
}
