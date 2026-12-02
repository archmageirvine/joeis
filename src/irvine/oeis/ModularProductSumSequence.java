package irvine.oeis;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts multisets of unordered pairs with a prescribed sum of products modulo n.
 * @author Gregory Morse
 */
public class ModularProductSumSequence extends Sequence1 {

  private static final class Counts {
    private final long[] mHistogram;
    private final int mModulus;
    private int mDigits;
    private int mShift;
    private Z mMask;
    private Z mEndMask;
    private Z[] mPower;
    private Z[] mCoefficients;
    private int mDone;

    private Counts(final int modulus, final int trim) {
      mModulus = modulus;
      mHistogram = new long[modulus];
      final int upper = modulus - Math.max(1, trim);
      if (upper < trim) {
        return;
      }
      // Among the ordered pairs, a first factor of gcd d with n
      // gives d choices of second factor for each multiple of d.
      for (final Z dd : Jaguar.factor(modulus).divisors()) {
        final int d = dd.intValueExact();
        final long count = d * Functions.PHI.l(modulus / d);
        for (int j = 0; j < modulus; j += d) {
          mHistogram[j] += count;
        }
      }
      final int[] excluded = trim == 0 ? new int[0] : trim == 1 ? new int[] {0} : new int[] {0, 1, modulus - 1};
      for (final int a : excluded) {
        for (int b = 0; b < modulus; ++b) {
          mHistogram[product(a, b)] -= 2;
        }
        for (final int b : excluded) {
          ++mHistogram[product(a, b)];
        }
      }
      for (int a = trim; a <= upper; ++a) {
        ++mHistogram[product(a, a)];
      }
      for (int j = 0; j < modulus; ++j) {
        mHistogram[j] /= 2;
      }
    }

    private int product(final int a, final int b) {
      return (int) ((long) a * b % mModulus);
    }

    private Z powerSum(final int exponent) {
      final long[] residues = new long[mModulus];
      for (int j = 0; j < mModulus; ++j) {
        residues[product(j, exponent)] += mHistogram[j];
      }
      final byte[] data = new byte[Math.multiplyExact(mModulus, mDigits)];
      for (int j = 0; j < mModulus; ++j) {
        int pos = data.length - j * mDigits;
        for (long v = residues[j]; v != 0; v >>>= Byte.SIZE) {
          data[--pos] = (byte) v;
        }
      }
      return Z.valueOf(new BigInteger(1, data));
    }

    private void expand(final int pairs) {
      if (mPower == null || mPower.length <= pairs) {
        final int capacity = mPower == null ? pairs : Math.max(pairs, (mPower.length - 1) * 2);
        // The degree-k Newton numerator contains no more than k*n^(2k)
        // objects. Give every residue digit enough room to prevent carries.
        final int bits = Integer.SIZE - Integer.numberOfLeadingZeros(mModulus);
        final long width = 2L * capacity * bits + Integer.SIZE - Integer.numberOfLeadingZeros(capacity);
        mDigits = Math.toIntExact(width / Byte.SIZE + 1);
        final int radix = Math.multiplyExact(Byte.SIZE, mDigits);
        mShift = Math.multiplyExact(radix, mModulus);
        mMask = Z.ONE.shiftLeft(radix).subtract(1);
        mEndMask = Z.ONE.shiftLeft(mShift).subtract(1);
        mPower = new Z[capacity + 1];
        mCoefficients = new Z[capacity + 1];
        mCoefficients[0] = Z.ONE;
        mDone = 0;
      }
      while (mDone < pairs) {
        final int k = ++mDone;
        mPower[k] = powerSum(k);
        Z sum = Z.ZERO;
        // Complete homogeneous symmetric polynomials: k*h_k = sum_j p_j*h_(k-j).
        for (int j = 1; j <= k; ++j) {
          sum = sum.add(mPower[j].multiply(mCoefficients[k - j]));
        }
        // Fold a polynomial product modulo x^n - 1, then divide each digit by k.
        mCoefficients[k] = sum.and(mEndMask).add(sum.shiftRight(mShift)).divide(k);
      }
    }

    private Z count(final int pairs, final int target) {
      if (target >= mModulus) {
        return Z.ZERO;
      }
      if (pairs == 1) {
        return Z.valueOf(mHistogram[target]);
      }
      if (pairs == 2) {
        Z sum = Z.ZERO;
        for (int j = 0; j < mModulus; ++j) {
          sum = sum.add(Z.valueOf(mHistogram[j]).multiply(mHistogram[Math.floorMod(target - j, mModulus)]));
          if (product(j, 2) == target) {
            sum = sum.add(mHistogram[j]);
          }
        }
        return sum.divide2();
      }
      expand(pairs);
      return mCoefficients[pairs].shiftRight(Math.multiplyExact(mDigits * Byte.SIZE, target)).and(mMask);
    }
  }

  private final int mPairs;
  private final int mTrim;
  private final int mResidue;
  private int mN = 0;

  /**
   * Count multisets of a fixed size.
   * @param pairs number of pairs
   * @param trim smallest allowed factor (the upper bound is n - max(1, trim))
   * @param residue target least nonnegative residue
   */
  protected ModularProductSumSequence(final int pairs, final int trim, final int residue) {
    mPairs = pairs;
    mTrim = trim;
    mResidue = residue;
  }

  @Override
  public Z next() {
    return new Counts(++mN, mTrim).count(mPairs, mResidue);
  }

  /** Count by modulus and multiset size, read by antidiagonals. */
  public static class Table extends UpperLeftTriangle {
    private final Map<Integer, Counts> mCache = new HashMap<>();
    private final int mTrim;
    private final int mResidue;

    /**
     * Construct the array.
     * @param trim smallest allowed factor (the upper bound is n - max(1, trim))
     * @param residue target least nonnegative residue
     */
    protected Table(final int trim, final int residue) {
      super(1, 1, 1, -1);
      mTrim = trim;
      mResidue = residue;
    }

    @Override
    public Z matrixElement(final int n, final int k) {
      return mCache.computeIfAbsent(n, m -> new Counts(m, mTrim)).count(k, mResidue);
    }
  }
}
