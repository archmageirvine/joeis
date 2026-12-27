package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Count partitions by the sum of reciprocal powers of their parts.
 * @author Gregory Morse
 */
public class ReciprocalPartitionSequence extends AbstractSequence {

  /** Conditions on the sum. */
  public enum Target {
    /** Positive integer. */
    INTEGER,
    /** Exactly one. */
    UNIT,
    /** Reciprocal of a positive integer. */
    RECIPROCAL
  }

  private final int mPower;
  private final Target mTarget;
  private final boolean mCoprime;
  private final boolean mAperiodic;
  private int mN;
  private int[] mPart;
  private Z[] mStep;
  private Z[] mScale;
  private Z[] mWeight;
  private Z[] mCounts = new Z[0];

  /**
   * Construct the sequence.
   * @param offset first index
   * @param power exponent of the reciprocal, or zero for reciprocal factorials
   * @param target condition on the sum
   * @param coprime require relatively prime parts
   * @param aperiodic require relatively prime multiplicities
   */
  protected ReciprocalPartitionSequence(final int offset, final int power, final Target target, final boolean coprime, final boolean aperiodic) {
    super(offset);
    mN = offset - 1;
    mPower = power;
    mTarget = target;
    mCoprime = coprime;
    mAperiodic = aperiodic;
  }

  private boolean accept(final Z num, final Z den) {
    switch (mTarget) {
      case INTEGER:
        return num.mod(den).isZero();
      case UNIT:
        return num.equals(den);
      default:
        return den.mod(num).isZero();
    }
  }

  private void count(final int n, final int max, final Z num, final Z den, final int gcd, final int period) {
    if (n > 0 && (!mCoprime || gcd == 1) && (!mAperiodic || period == 1) && accept(num, den)) {
      mCounts[n] = mCounts[n].add(1);
    }
    if (mTarget != Target.INTEGER && num.compareTo(den) >= 0) {
      return;
    }
    Z step = null;
    for (int i = max; i > 0; --i) {
      final int k = mPart[i];
      if (n + k >= mCounts.length) {
        continue;
      }
      // Further terms add multiples of step. For a reciprocal, the
      // final numerator divides den and has fixed gcd with step.
      if (!mStep[i].equals(step)) {
        step = mStep[i];
        if (mTarget == Target.RECIPROCAL) {
          if (num.compareTo(mScale[i].multiply(num.gcd(step))) >= 0) {
            break;
          }
        } else if (!num.mod(step).isZero()) {
          break;
        }
      }
      Z s = num;
      final int g = Functions.GCD.i(gcd, k);
      for (int j = 1, t = n + k; t < mCounts.length; ++j, t += k) {
        s = s.add(mWeight[k]);
        if (mTarget != Target.INTEGER && s.compareTo(den) > 0) {
          break;
        }
        count(t, i - 1, s, den, g, Functions.GCD.i(period, j));
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      final int size = mN + 10;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      mStep = new Z[size];
      mScale = new Z[size];
      mWeight = new Z[size];
      // Process parts introducing the largest prime powers first, so that
      // their denominators must cancel early in the search.
      mPart = new int[size];
      Z den = Z.ONE;
      int used = 0;
      for (int k = 1; k < size; ++k) {
        mWeight[k] = mPower == 0 ? Functions.FACTORIAL.z(k) : Z.valueOf(k).pow(mPower);
      }
      for (int k = 1; k < size; ++k) {
        if (mWeight[k] == null) {
          continue;
        }
        den = den.lcm(mWeight[k]);
        for (int j = k; j < size; ++j) {
          if (mWeight[j] != null && den.mod(mWeight[j]).isZero()) {
            mPart[++used] = j;
            mScale[used] = den;
            mWeight[j] = null;
          }
        }
      }
      for (int i = 1; i < size; ++i) {
        mStep[i] = den.divide(mScale[i]);
        mWeight[i] = den.divide(mPower == 0 ? Functions.FACTORIAL.z(i) : Z.valueOf(i).pow(mPower));
      }
      count(0, size - 1, Z.ZERO, den, 0, 0);
    }
    return mCounts[mN];
  }
}
