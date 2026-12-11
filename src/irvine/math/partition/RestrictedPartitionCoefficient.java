package irvine.math.partition;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Coefficients of the product of reciprocal factors 1 - x^j for 1 &lt;= j &lt;= a bound.
 * @author Gregory Morse
 */
public final class RestrictedPartitionCoefficient {

  private static final int DENSE_LIMIT = 4096;

  private RestrictedPartitionCoefficient() {
  }

  private static Z small(final int index, final int bound) {
    final Z[] counts = new Z[index + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int j = 1; j <= bound && j <= index; ++j) {
      for (int k = j; k <= index; ++k) {
        counts[k] = counts[k].add(counts[k - j]);
      }
    }
    return counts[index];
  }

  /**
   * Count partitions with parts no greater than the bound, allowing an arbitrary-size index.
   * @param index integer being partitioned
   * @param bound greatest allowed part
   * @return the number of partitions
   */
  public static Z count(final Z index, final int bound) {
    if (index.signum() < 0) {
      return Z.ZERO;
    }
    if (index.isZero()) {
      return Z.ONE;
    }
    if (bound <= 0) {
      return Z.ZERO;
    }
    if (index.compareTo(Z.valueOf(DENSE_LIMIT)) <= 0) {
      return small(index.intValueExact(), bound);
    }

    final int degree = Math.toIntExact((long) bound * (bound + 1L) / 2);
    final int[] powers = new int[bound + 1];
    Arrays.fill(powers, 1);
    final Z[] numerator = new Z[degree + 1];
    numerator[0] = Z.ONE;
    final Z[] product = new Z[Math.addExact(Math.multiplyExact(2, degree), 1)];
    int last = 0;
    Z n = index;
    while (!n.isZero()) {
      final int cutoff = n.compareTo(Z.valueOf(product.length)) < 0 ? n.intValueExact() : product.length - 1;
      Arrays.fill(product, null);
      System.arraycopy(numerator, 0, product, 0, last + 1);
      // Multiply P(x) by Q(-x), keeping Q factored in the sparse binomials.
      for (int j = 1; j <= bound; ++j) {
        final boolean plus = (j & 1) != 0;
        for (int p = 0; p < powers[j]; ++p) {
          last = Math.min(cutoff, last + j);
          for (int k = last; k >= j; --k) {
            final Z value = product[k - j];
            if (value != null && !value.isZero()) {
              final Z prev = product[k];
              product[k] = prev == null ? (plus ? value : value.negate()) : prev.signedAdd(plus, value);
            }
          }
        }
      }
      // In Q(x)Q(-x), odd j stays at j after replacing x^2 by x,
      // and each even j gives two factors with exponent j/2.
      for (int j = 2; j <= bound; j += 2) {
        powers[j / 2] += 2 * powers[j];
        powers[j] = 0;
      }
      final int parity = n.isOdd() ? 1 : 0;
      if (last < parity) {
        return Z.ZERO;
      }
      last = (last - parity) / 2;
      for (int j = 0; j <= last; ++j) {
        numerator[j] = product[2 * j + parity];
      }
      n = n.shiftRight(1);
    }
    return numerator[0] == null ? Z.ZERO : numerator[0];
  }
}
