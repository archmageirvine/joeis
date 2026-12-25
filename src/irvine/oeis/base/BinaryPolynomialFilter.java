package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Filters the indexes of binary and signed binary polynomials.
 * @author Gregory Morse
 */
public class BinaryPolynomialFilter extends Sequence1 {

  /** Polynomial property to test. */
  protected enum Test {
    /** Vanishes at -1. */
    MINUS_ONE,
    /** Vanishes at zero. */
    ZERO,
    /** Vanishes at 1. */
    ONE,
    /** Vanishes at i. */
    IMAGINARY,
    /** Vanishes at a primitive cube root of unity. */
    CUBIC_ROOT,
    /** Has no odd powers. */
    EVEN,
    /** Has no even powers. */
    ODD
  }

  private final boolean mSigned;
  private final Test mTest;
  private final int mStep;
  private final int mDivisor;
  private Z mN = Z.ZERO;
  private Z mStart = Z.ONE;
  private Z mLeading = Z.ONE;

  /**
   * Construct the filter.
   * @param signed use the ordering of A206821 instead of binary encoding
   * @param test polynomial property
   * @param step scan only multiples of this value
   * @param divisor divide the accepted indexes by this value
   */
  protected BinaryPolynomialFilter(final boolean signed, final Test test, final int step, final int divisor) {
    mSigned = signed;
    mTest = test;
    mStep = step;
    mDivisor = divisor;
  }

  private boolean accept(final Z bits, final int sign) {
    int parity = 0;
    final int[] c = new int[mTest == Test.CUBIC_ROOT ? 3 : 4];
    final int degree = bits.bitLength() - 1;
    for (int j = 0; j <= degree; ++j) {
      if (bits.testBit(j)) {
        parity |= 1 << (j & 1);
        c[j % c.length] += j == degree ? 1 : sign;
      }
    }
    switch (mTest) {
      case IMAGINARY:
        return c[0] == c[2] && c[1] == c[3];
      case CUBIC_ROOT:
        return c[0] == c[1] && c[1] == c[2];
      case MINUS_ONE:
        return c[0] + c[2] == c[1] + c[3];
      case ONE:
        return c[0] + c[1] + c[2] + c[3] == 0;
      case ZERO:
        return !bits.testBit(0);
      case EVEN:
        return parity == 1;
      default:
        return parity == 2;
    }
  }

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(mStep);
      if (!mSigned) {
        if (accept(mN, 1)) {
          return mN.divide(mDivisor);
        }
      } else {
        final boolean initial = mLeading.compareTo(Z.FOUR) < 0;
        Z k = mN.subtract(mStart);
        if (k.equals(initial ? mLeading : mLeading.multiply2().subtract(1))) {
          mStart = mN;
          mLeading = mLeading.multiply2();
          k = Z.ZERO;
        }
        final boolean positive = k.compareTo(mLeading) >= 0;
        final Z bits = mLeading.add(positive ? k.subtract(mLeading).add(1) : k);
        if (accept(bits, initial || positive ? 1 : -1)) {
          return mN;
        }
      }
    }
  }
}
