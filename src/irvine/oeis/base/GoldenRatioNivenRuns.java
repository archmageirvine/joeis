package irvine.oeis.base;

import irvine.math.z.Z;

/**
 * Niven runs for Wythoff and Stolarsky representations.
 * @author Gregory Morse
 */
public class GoldenRatioNivenRuns extends RepresentationNivenRuns {

  private static final double INV_PHI = 0.6180339887498948482;
  private static final int CUTOFF = 1 << 20;
  private static final byte[] WYTHOFF = weights(false);
  private static final byte[] STOLARSKY = weights(true);
  private final boolean mStolarsky;

  /**
   * Construct the start positions of qualifying runs.
   * @param stolarsky true for Stolarsky; false for Wythoff
   * @param length run length
   */
  protected GoldenRatioNivenRuns(final boolean stolarsky, final int length) {
    super(length);
    mStolarsky = stolarsky;
  }

  private static Z quotient(final Z n, final boolean nearest) {
    // The irrational part is positive; integer square root suffices before halving.
    final Z difference = n.square().multiply(5).sqrt().subtract(n);
    return (nearest ? difference.add(1) : difference).shiftRight(1);
  }

  private static long quotient(final long n, final boolean nearest) {
    if (n < 1L << 47) {
      final double approx = n * INV_PHI + (nearest ? 0.5 : 0);
      final long integer = (long) approx;
      final double fraction = approx - integer;
      // Include rounding of the constant, the multiplication and the addition.
      final double error = Math.scalb((double) (n + 1), -50);
      if (fraction > error && 1 - fraction > error) {
        return integer;
      }
    }
    return quotient(Z.valueOf(n), nearest).longValueExact();
  }

  private static byte[] weights(final boolean stolarsky) {
    final byte[] weights = new byte[CUTOFF];
    weights[1] = (byte) (stolarsky ? 0 : 1);
    // The Wythoff code of 2 is the single digit zero.
    for (int n = stolarsky ? 2 : 3; n < weights.length; ++n) {
      final long low = quotient(n, false);
      if (stolarsky) {
        final long nearest = quotient(n, true);
        final boolean one = n == nearest + quotient(nearest, true);
        weights[n] = (byte) ((one ? 1 : 0) + weights[(int) (one ? nearest : n - low)]);
      } else {
        final long next = quotient(n + 1L, false);
        weights[n] = next != low ? (byte) (1 + weights[(int) next]) : weights[(int) quotient(next + 1, false)];
      }
    }
    return weights;
  }

  @Override
  protected int weight(long n) {
    int sum = 0;
    while (n >= CUTOFF) {
      final long low = quotient(n, false);
      if (mStolarsky) {
        final long nearest = quotient(n, true);
        if (n == nearest + quotient(nearest, true)) {
          ++sum;
          n = nearest;
        } else {
          n -= low;
        }
      } else {
        final long next = quotient(n + 1, false);
        if (next != low) {
          ++sum;
          n = next;
        } else {
          n = quotient(next + 1, false);
        }
      }
    }
    return sum + (mStolarsky ? STOLARSKY : WYTHOFF)[(int) n];
  }

  @Override
  protected int weight(Z n) {
    int sum = 0;
    while (n.bitLength() > 40) {
      final Z low = quotient(n, false);
      if (mStolarsky) {
        final Z nearest = quotient(n, true);
        if (n.equals(nearest.add(quotient(nearest, true)))) {
          ++sum;
          n = nearest;
        } else {
          n = n.subtract(low);
        }
      } else {
        final Z next = quotient(n.add(1), false);
        if (!next.equals(low)) {
          ++sum;
          n = next;
        } else {
          n = quotient(next.add(1), false);
        }
      }
    }
    return sum + weight(n.longValueExact());
  }
}
