package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Ramanujan's Rogers-Ramanujan dissections as theta sums times the partition generating function.
 * @author Gregory Morse
 */
public class RamanujanThetaPartitions extends Sequence0 {

  private final int mShiftA;
  private final int mLinearA;
  private final int mSignA;
  private final int mShiftB;
  private final int mLinearB;
  private final int mSignB;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param shiftA shift of the first theta sum
   * @param linearA linear coefficient in the first quadratic exponent
   * @param signA sign of the first theta sum
   * @param shiftB shift of the second theta sum
   * @param linearB linear coefficient in the second quadratic exponent
   * @param signB sign of the second theta sum
   */
  protected RamanujanThetaPartitions(final int shiftA, final int linearA, final int signA,
                                     final int shiftB, final int linearB, final int signB) {
    mShiftA = shiftA;
    mLinearA = linearA;
    mSignA = signA;
    mShiftB = shiftB;
    mLinearB = linearB;
    mSignB = signB;
  }

  private static Z convolve(final int n, final int linear) {
    if (n < 0) {
      return Z.ZERO;
    }
    Z result = Functions.PARTITIONS.z(n);
    for (long k = 1; k * (75 * k - Math.abs(linear)) / 2 <= n; ++k) {
      final long shift = 75 * k * k;
      final Z pos = Functions.PARTITIONS.z(n - (shift + linear * k) / 2);
      final Z neg = Functions.PARTITIONS.z(n - (shift - linear * k) / 2);
      result = result.signedAdd((k & 1) == 0, pos.add(neg));
    }
    return result;
  }

  @Override
  public Z next() {
    ++mN;
    return Z.ZERO.signedAdd(mSignA > 0, convolve(mN - mShiftA, mLinearA))
      .signedAdd(mSignB > 0, convolve(mN - mShiftB, mLinearB));
  }
}
