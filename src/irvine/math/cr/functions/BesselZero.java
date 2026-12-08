package irvine.math.cr.functions;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * The first positive zero of J_n or its derivative, for integer order n.
 * @author Gregory Morse
 */
public final class BesselZero extends CR {

  private final int mOrder;
  private final boolean mDerivative;
  private Z mLower;
  private int mBits;

  /**
   * Construct the first positive zero.
   * @param order nonnegative order
   * @param derivative true for a zero of the derivative
   */
  public BesselZero(final int order, final boolean derivative) {
    if (order < 0) {
      throw new IllegalArgumentException("Negative Bessel order");
    }
    // J_0' = -J_1; ignore the zero at the origin.
    mOrder = order == 0 && derivative ? 1 : order;
    mDerivative = derivative && order != 0;
  }

  private int sign(final Z x, final int bits) {
    final Z y = x.square();
    final int scale = Math.addExact(Math.multiplyExact(2, bits), 2);
    for (int p = Math.max(32, bits + 16); ; p += 32) {
      Z lo = Z.valueOf(mDerivative ? mOrder : 1).shiftLeft(p);
      Z hi = lo;
      Z lowerSum = lo;
      Z upperSum = hi;
      for (long j = 0; ; ++j) {
        // After removing the positive power of x/2, J_n has terms
        // y^j/(j!(n+1)_j). Differentiation adds the factor n+2j.
        final long weight = mOrder + 2 * j;
        final Z num = mDerivative ? y.multiply(weight + 2) : y;
        Z den = Z.valueOf(j + 1).multiply(mOrder + j + 1).shiftLeft(scale);
        if (mDerivative) {
          den = den.multiply(weight);
        }
        lo = lo.multiply(num).divide(den);
        hi = hi.multiply(num).add(den).subtract(1).divide(den);
        // The term ratios decrease. Once below one, the next term
        // bounds the entire alternating remainder.
        if (num.compareTo(den) <= 0 && hi.compareTo(Z.ONE) <= 0) {
          if (lowerSum.compareTo(hi) > 0) {
            return 1;
          }
          if (upperSum.compareTo(hi.negate()) < 0) {
            return -1;
          }
          break;
        }
        if ((j & 1) == 0) {
          lowerSum = lowerSum.subtract(hi);
          upperSum = upperSum.subtract(lo);
        } else {
          lowerSum = lowerSum.add(lo);
          upperSum = upperSum.add(hi);
        }
      }
    }
  }

  private Z isolate() {
    // J_n has no positive zero before n (J_0 is positive on [0,1]).
    // Consecutive zeros of sqrt(x) J_n(x) above this point are more
    // than one unit apart by Sturm comparison. Its first zero follows
    // the first positive derivative zero of J_n by more than pi/2:
    // at that derivative zero sqrt(x) J_n(x) and its slope are positive.
    long x = Math.max(1, mOrder);
    while (sign(Z.valueOf(x + 1), 0) > 0) {
      ++x;
    }
    return Z.valueOf(x);
  }

  /**
   * Return the nearest integer to the zero.
   * @return the rounded zero
   */
  public Z nearest() {
    final Z lower = isolate();
    return sign(lower.shiftLeft(1).add(1), 1) > 0 ? lower.add(1) : lower;
  }

  @Override
  protected Z approximate(final int precision) {
    if (mLower == null) {
      mLower = isolate();
    }
    while (mBits < 2 - precision) {
      mLower = mLower.shiftLeft(1);
      final Z mid = mLower.add(1);
      // Siegel's theorem excludes nonzero algebraic zeros of J_n and J_n'.
      if (sign(mid, ++mBits) > 0) {
        mLower = mid;
      }
    }
    return CR.scale(mLower.shiftLeft(1).add(1), -precision - mBits - 1);
  }
}
