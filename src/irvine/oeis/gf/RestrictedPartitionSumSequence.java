package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Weighted sums of q-binomial terms with denominators prod(1-x^j, j=1..k).
 * @author Gregory Morse
 */
public class RestrictedPartitionSumSequence extends AbstractSequence {

  private final boolean mDistinct;
  private final int mDivisor;
  private final IntFunction<Z> mWeight;
  private final List<Z> mWeights = new ArrayList<>();
  private final List<List<Z>> mPartitions = new ArrayList<>();
  private int mN;

  /**
   * Construct the series.
   * @param offset first sequence index
   * @param distinct whether the numerator shift is triangular rather than linear
   * @param divisor common divisor
   * @param weight multiplier of the kth summand
   */
  protected RestrictedPartitionSumSequence(final int offset, final boolean distinct, final int divisor,
                                           final IntFunction<Z> weight) {
    super(offset);
    mN = offset - 1;
    mDistinct = distinct;
    mDivisor = divisor;
    mWeight = weight;
  }

  /**
   * Project a signed power of a quadratic unit onto a linear combination of its coordinates.
   * @param k exponent of the unit
   * @param square square of the unit
   * @param inverse whether the q-binomial expansion has no alternating sign
   * @param real coefficient of the scalar coordinate
   * @param imaginary coefficient of the quadratic coordinate
   * @return the projected power
   */
  protected static Z quadraticWeight(final int k, final int square, final boolean inverse,
                                     final int real, final int imaginary) {
    final boolean odd = (k & 1) != 0;
    return Z.valueOf(square).pow(k / 2).multiply(odd ? (inverse ? imaginary : -imaginary) : real);
  }

  private Z partitions(final int parts, final int degree) {
    if (degree == 0) {
      return Z.ONE;
    }
    if (parts == 0) {
      return Z.ZERO;
    }
    final int k = Math.min(parts, degree);
    final List<Z> row = mPartitions.get(k - 1);
    while (row.size() <= degree) {
      final int j = row.size();
      Z total = partitions(k - 1, j);
      if (j >= k) {
        total = total.add(row.get(j - k));
      }
      row.add(total);
    }
    return row.get(degree);
  }

  @Override
  public Z next() {
    final int n = ++mN;
    Z total = n == 0 ? mWeight.apply(0) : Z.ZERO;
    for (int k = 1; ; ++k) {
      final long shift = mDistinct ? (long) k * (k + 1) / 2 : k;
      if (shift > n) {
        break;
      }
      if (mPartitions.size() < k) {
        final List<Z> row = new ArrayList<>();
        row.add(Z.ONE);
        mPartitions.add(row);
        mWeights.add(mWeight.apply(k));
      }
      final Z weight = mWeights.get(k - 1);
      if (!weight.isZero()) {
        total = total.add(weight.multiply(partitions(k, n - (int) shift)));
      }
    }
    if (mDivisor == 1) {
      return total;
    }
    final Z[] qr = total.divideAndRemainder(mDivisor);
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    return qr[0];
  }
}
