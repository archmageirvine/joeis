package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients counting ordered sums of integer powers.
 * @author Gregory Morse
 */
public class PowerSumCoefficientSequence extends AbstractSequence {

  private final int mPower;
  private final int mMaxBase;
  private final boolean mSigned;
  private final LongUnaryOperator mLength;
  private final LongUnaryOperator mTarget;
  private final Z mShift;
  private final ArrayList<Integer> mGaps = new ArrayList<>();
  private final ArrayList<Z> mCoefficients = new ArrayList<>();
  private long mN;
  private long mBase;
  private long mParts = -1;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param power power of each summand
   * @param firstBase least nonnegative base
   * @param maxBase greatest base
   * @param signed whether positive even powers allow both signs
   * @param length number of summands as a function of the index
   * @param target sum as a function of the index
   */
  protected PowerSumCoefficientSequence(final int offset, final int power, final int firstBase, final int maxBase,
                                        final boolean signed, final LongUnaryOperator length, final LongUnaryOperator target) {
    super(offset);
    if (power < 1 || firstBase < 0 || firstBase > maxBase || signed && (firstBase != 0 || (power & 1) != 0)) {
      throw new IllegalArgumentException();
    }
    mN = offset - 1L;
    mPower = power;
    mMaxBase = maxBase;
    mSigned = signed;
    mShift = Z.valueOf(firstBase).pow(power);
    mBase = firstBase + 1L;
    mLength = length;
    mTarget = target;
  }

  /**
   * Construct a sequence with unbounded base.
   * @param offset first sequence index
   * @param power power of each summand
   * @param firstBase least nonnegative base
   * @param signed whether positive even powers allow both signs
   * @param length number of summands as a function of the index
   * @param target sum as a function of the index
   */
  protected PowerSumCoefficientSequence(final int offset, final int power, final int firstBase, final boolean signed,
                                        final LongUnaryOperator length, final LongUnaryOperator target) {
    this(offset, power, firstBase, Integer.MAX_VALUE, signed, length, target);
  }

  @Override
  public Z next() {
    final long target = mTarget.applyAsLong(++mN);
    final long parts = mLength.applyAsLong(mN);
    if (parts == 0) {
      return target == 0 ? Z.ONE : Z.ZERO;
    }
    final Z degree = Z.valueOf(target).subtract(mShift.multiply(parts));
    if (degree.signum() < 0) {
      return Z.ZERO;
    }
    final int limit = degree.intValueExact();
    while (mBase <= mMaxBase) {
      final Z gap = Z.valueOf(mBase).pow(mPower).subtract(mShift);
      if (gap.compareTo(degree) > 0) {
        break;
      }
      mGaps.add(gap.intValueExact());
      ++mBase;
    }
    if (mParts != parts) {
      mCoefficients.clear();
      mCoefficients.add(Z.ONE);
      mParts = parts;
    }
    // For C(x) = F(x)^parts and F(0) = 1, use F C' = parts F' C.
    while (mCoefficients.size() <= limit) {
      final int k = mCoefficients.size();
      Z s = Z.ZERO;
      for (int i = 0; i < mGaps.size(); ++i) {
        final int d = mGaps.get(i);
        if (d > k) {
          break;
        }
        final Z v = mCoefficients.get(k - d);
        if (!v.isZero()) {
          s = s.add(v.multiply(Math.multiplyExact(parts, (long) d) + d - k));
        }
      }
      mCoefficients.add((mSigned ? s.multiply2() : s).divide(k));
    }
    return mCoefficients.get(limit);
  }
}
