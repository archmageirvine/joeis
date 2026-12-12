package irvine.oeis;

import java.math.BigInteger;

import irvine.math.z.Z;

/**
 * Counts multisets of sorted zero-sum rows with a bound on their total squared norm.
 * @author Gregory Morse
 */
public class ZeroSumRowEnergySequence extends Sequence1 {

  private final int mRows;
  private final int mColumns;
  private Z[] mCounts = {Z.ONE};
  private int mN = 0;

  /**
   * Count matrices whose sum of squared entries is at most twice the index squared.
   * @param rows number of rows
   * @param columns row length, either 2 or 3
   */
  public ZeroSumRowEnergySequence(final int rows, final int columns) {
    if (rows < 1 || columns < 2 || columns > 3) {
      throw new IllegalArgumentException();
    }
    mRows = rows;
    mColumns = columns;
  }

  private int[] histogram(final int n, final int limit) {
    final int[] histogram = new int[limit + 1];
    if (mColumns == 2) {
      for (int t = 0; t <= n; ++t) {
        histogram[t * t] = 1; // (-t, t)
      }
    } else {
      // The sorted row is (-a, a-b, b). Its half-energy is a^2-a*b+b^2.
      // Since this is at least 3*a^2/4 and 3*b^2/4, 2*n bounds both ends.
      for (int a = 0; a <= 2 * n; ++a) {
        for (int b = (a + 1) / 2; b <= Math.min(2 * a, 2 * n); ++b) {
          final long energy = (long) a * a - (long) a * b + (long) b * b;
          if (energy <= limit) {
            ++histogram[(int) energy];
          }
        }
      }
    }
    return histogram;
  }

  private static int bits(final long n) {
    return Long.SIZE - Long.numberOfLeadingZeros(n);
  }

  private static BigInteger powerSum(final int[] histogram, final int k, final int bytes, final int length) {
    final byte[] digits = new byte[length];
    for (int e = 0; e <= (histogram.length - 1) / k; ++e) {
      int at = length - 1 - e * k * bytes;
      for (int value = histogram[e]; value != 0; value >>>= Byte.SIZE) {
        digits[at--] = (byte) value;
      }
    }
    return new BigInteger(1, digits);
  }

  private Z[] counts(final int n) {
    final int limit = Math.multiplyExact(n, n);
    final int[] histogram = histogram(n, limit);
    long types = 0;
    for (final int count : histogram) {
      types += count;
    }
    // At most r*types^r assignments occur in a numerator for r rows.
    // Packing coefficients in wider blocks makes integer multiplication exact.
    final int bytes = (mRows * bits(types) + bits(mRows) + Byte.SIZE - 1) / Byte.SIZE;
    final int length = Math.multiplyExact(histogram.length, bytes);
    final BigInteger mask = BigInteger.ONE.shiftLeft(Math.multiplyExact(length, Byte.SIZE)).subtract(BigInteger.ONE);
    final BigInteger[] powers = new BigInteger[mRows + 1];
    final BigInteger[] multisets = new BigInteger[mRows + 1];
    multisets[0] = BigInteger.ONE;
    for (int r = 1; r <= mRows; ++r) {
      powers[r] = powerSum(histogram, r, bytes, length);
      BigInteger numerator = BigInteger.ZERO;
      // Marking one row in the cycle index gives r*C_r(x) = sum C_{r-k}(x)*H(x^k).
      for (int k = 1; k <= r; ++k) {
        numerator = numerator.add(multisets[r - k].multiply(powers[k]));
      }
      // Each retained coefficient is divisible by r, so packed division is exact.
      multisets[r] = numerator.and(mask).divide(BigInteger.valueOf(r));
    }
    final byte[] coefficients = multisets[mRows].toByteArray();
    final Z[] counts = new Z[n + 1];
    Z total = Z.ZERO;
    int step = 0;
    for (int e = 0; e <= limit; ++e) {
      final int end = Math.max(0, coefficients.length - e * bytes);
      final int start = Math.max(0, end - bytes);
      if (end > start) {
        total = total.add(Z.valueOf(new BigInteger(1, coefficients, start, end - start)));
      }
      if (e == step * step) {
        counts[step++] = total;
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = counts(Math.multiplyExact(mN, 2));
    }
    return mCounts[mN];
  }
}
