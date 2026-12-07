package irvine.oeis.cons;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntFunction;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Certified decimal expansions of constants from complementary Fibonacci-type recurrences.
 * @author Gregory Morse
 */
public abstract class ComplementaryRecurrenceConstant extends RealConstantSequence {

  /** Polynomially bounded perturbation of a two-term recurrence. */
  @FunctionalInterface
  protected interface Forcing {
    /**
     * Return the forcing term.
     * @param n index
     * @param b complement sequence accessor
     * @return the additive term in the recurrence
     */
    Z at(int n, IntFunction<Z> b);
  }

  private static final class Recurrence {
    private final int mLinear;
    private final Forcing mForcing;
    private final Set<Z> mUsed = new HashSet<>();
    private final List<Z> mComplement = new ArrayList<>();
    private Z mLeast = Z.ONE;
    private Z mPrevious;
    private Z mCurrent;
    private int mN = 1;

    private Recurrence(final int linear, final int first, final int second, final int[] complement, final Forcing forcing) {
      mLinear = linear;
      mForcing = forcing;
      mPrevious = Z.valueOf(first);
      mCurrent = Z.valueOf(second);
      mUsed.add(mPrevious);
      mUsed.add(mCurrent);
      for (final int v : complement) {
        final Z value = Z.valueOf(v);
        mComplement.add(value);
        mUsed.add(value);
      }
    }

    private Z complement(final int index) {
      while (mComplement.size() <= index) {
        while (!mUsed.add(mLeast)) {
          mLeast = mLeast.add(1);
        }
        mComplement.add(mLeast);
      }
      return mComplement.get(index);
    }

    private void advance() {
      final Z next = mCurrent.multiply(mLinear).add(mPrevious).add(mForcing.at(++mN, this::complement));
      mUsed.add(next);
      mPrevious = mCurrent;
      mCurrent = next;
    }
  }

  private static final class RecurrenceReal extends CR {
    private final int mLinear;
    private final int mFirst;
    private final int mSecond;
    private final int[] mComplement;
    private final Forcing mForcing;
    private final boolean mLimitingPower;

    private RecurrenceReal(final int linear, final int first, final int second, final int[] complement, final Forcing forcing,
                           final boolean limitingPower) {
      mLinear = linear;
      mFirst = first;
      mSecond = second;
      mComplement = complement.clone();
      mForcing = forcing;
      mLimitingPower = limitingPower;
    }

    private Z sum(final Recurrence r, final int precision, final int bits) {
      int n = 35;
      // |d(n)| <= 25(n+1)^3 for d(n) = a(n) - g*a(n-1).
      // Beyond n=32, a(n) >= 512*2^floor((n-32)/3).
      // Bounding the tail in blocks of three gives 105300(n+2)^3 / 2^floor((n-32)/3).
      while (Z.valueOf(n + 2L).pow(3).multiply(105300).bitLength() + bits > (n - 32) / 3) {
        n += 3;
      }
      final int work = bits + Integer.SIZE - Integer.numberOfLeadingZeros(n);
      final Z root = Z.valueOf(mLinear * mLinear + 4L).shiftLeft(2L * work).sqrt();
      final Z g = Z.valueOf(mLinear).shiftLeft(work).add(root).divide2();
      Z total = Z.ZERO;
      while (true) {
        total = total.add(r.mCurrent.shiftLeft(work).divide(r.mPrevious).subtract(g).abs());
        if (r.mN == n) {
          break;
        }
        r.advance();
      }
      // The error from the floors is less than one unit per summand at working precision.
      return CR.scale(total, -work - precision);
    }

    private Z limit(final Recurrence r, final int precision, final int bits) {
      int n = 35;
      // Normalizing a(n)+a(n-1)/g by g^n sums c(k)/g^k.
      // Bound the remaining polynomial-geometric tail using g^2 > 2
      // and the sum of (j+1)^3*(2/3)^j, j >= 0, which is 333.
      while (Z.valueOf(n + 2L).pow(3).multiply(2664).bitLength() + bits > (n + 1) / 2) {
        n += 2;
      }
      while (r.mN < n) {
        r.advance();
      }
      final CR g = CR.valueOf(mLinear * mLinear + 4L).sqrt().add(CR.valueOf(mLinear)).multiply(CR.HALF);
      final CR numerator = g.multiply(CR.valueOf(r.mCurrent)).add(CR.valueOf(r.mPrevious));
      final CR denominator = g.pow(n - 1L).multiply(g.multiply(g).add(CR.ONE));
      // Leave two guard bits for the finite computable real, then round.
      return CR.scale(numerator.divide(denominator).getApprox(precision - 2), -2);
    }

    @Override
    protected Z approximate(final int precision) {
      final int bits = Math.max(0, -precision) + 4;
      final Recurrence r = new Recurrence(mLinear, mFirst, mSecond, mComplement, mForcing);
      return mLimitingPower ? limit(r, precision, bits) : sum(r, precision, bits);
    }
  }

  private int mIntegerDigits = -1;
  private String mDigits = "";
  private int mIndex;

  /**
   * Construct the decimal expansion.
   * For the supported recurrences the first 36 terms verify startup of
   * the growth bound, and the forcing is between -2(n+1) and 8(n+1)^3.
   * @param offset published OEIS offset
   * @param linear coefficient of the preceding term
   * @param first a(0)
   * @param second a(1)
   * @param complement initial terms of the complement
   * @param forcing additive term in the recurrence
   * @param limitingPower true for the limiting power ratio, false for the absolute ratio sum
   */
  protected ComplementaryRecurrenceConstant(final int offset, final int linear, final int first, final int second,
                                            final int[] complement, final Forcing forcing, final boolean limitingPower) {
    super(offset, new RecurrenceReal(linear, first, second, complement, forcing, limitingPower));
  }

  private int integerDigits() {
    int bits = 8;
    while (true) {
      final Z mid = getCR().getApprox(-bits);
      final Z lo = mid.subtract(1).shiftRight(bits);
      final Z hi = mid.add(1).shiftRight(bits);
      if (lo.equals(hi)) {
        return lo.isZero() ? 0 : lo.toString().length();
      }
      bits += 16;
    }
  }

  private void extend() {
    if (mIntegerDigits < 0) {
      mIntegerDigits = integerDigits();
    }
    final int digits = Math.max(16, 2 * mDigits.length());
    final Z scale = Z.TEN.pow(digits - mIntegerDigits);
    int bits = scale.bitLength() + 8;
    while (true) {
      final Z mid = getCR().getApprox(-bits);
      final Z lo = mid.subtract(1).multiply(scale).shiftRight(bits);
      final Z hi = mid.add(1).multiply(scale).shiftRight(bits);
      if (lo.equals(hi)) {
        final String value = lo.toString();
        mDigits = "0".repeat(Math.max(0, digits - value.length())) + value;
        return;
      }
      bits += 16;
    }
  }

  @Override
  public Z next() {
    if (mIndex == mDigits.length()) {
      extend();
    }
    return Z.valueOf(mDigits.charAt(mIndex++) - '0');
  }
}
