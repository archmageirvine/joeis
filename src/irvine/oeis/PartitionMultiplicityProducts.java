package irvine.oeis;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts for partitions with a prescribed product of positive multiplicities.
 * @author Gregory Morse
 */
public final class PartitionMultiplicityProducts {

  private final int mProduct;
  private Z[] mCoefficients = {};

  /**
   * Create a series for the indicated product of multiplicities.
   * @param product positive product
   */
  public PartitionMultiplicityProducts(final int product) {
    mProduct = product;
  }

  private static Z[] zeros(final int n) {
    final Z[] a = new Z[n + 1];
    Arrays.fill(a, Z.ZERO);
    return a;
  }

  private static int maxBits(final Z[] a) {
    int bits = 0;
    for (final Z c : a) {
      bits = Math.max(bits, c.abs().bitLength());
    }
    return bits;
  }

  private static BigInteger pack(final Z[] a, final int width, final int sign) {
    final byte[] blocks = new byte[Math.multiplyExact(a.length, width)];
    for (int i = 0; i < a.length; ++i) {
      if (a[i].signum() == sign) {
        final byte[] magnitude = a[i].abs().toByteArray();
        final int length = Math.min(width, magnitude.length);
        System.arraycopy(magnitude, magnitude.length - length, blocks, (a.length - i) * width - length, length);
      }
    }
    return new BigInteger(1, blocks);
  }

  private static BigInteger digit(final byte[] a, final int i, final int width) {
    final int last = a.length - i * width;
    if (last <= 0) {
      return BigInteger.ZERO;
    }
    final int length = Math.min(last, width);
    return new BigInteger(1, a, last - length, length);
  }

  private static Z[] multiply(final Z[] a, final Z[] b) {
    // Each coefficient sum has at most a.length products. Choose a byte
    // width that prevents carries, and multiply positive and negative parts separately.
    final int width = (maxBits(a) + maxBits(b) + Integer.SIZE - Integer.numberOfLeadingZeros(a.length) + 7) / 8;
    final BigInteger ap = pack(a, width, 1);
    final BigInteger an = pack(a, width, -1);
    final BigInteger bp = pack(b, width, 1);
    final BigInteger bn = pack(b, width, -1);
    final byte[] positive = ap.multiply(bp).add(an.multiply(bn)).toByteArray();
    final byte[] negative = ap.multiply(bn).add(an.multiply(bp)).toByteArray();
    final Z[] res = new Z[a.length];
    for (int i = 0; i < res.length; ++i) {
      res[i] = Z.valueOf(digit(positive, i, width).subtract(digit(negative, i, width)));
    }
    return res;
  }

  private static final class Series {
    private final int mLimit;
    private final Map<Integer, int[]> mDivisors = new HashMap<>();
    private final Map<Integer, Z[]> mLogDerivative = new HashMap<>();
    private final Map<Integer, Z[]> mNormalized = new HashMap<>();

    private Series(final int limit) {
      mLimit = limit;
    }

    private int[] divisors(final int d) {
      return mDivisors.computeIfAbsent(d, k -> Arrays.stream(Jaguar.factor(k).divisors()).mapToInt(Z::intValueExact).toArray());
    }

    private void orderedFactors(final Map<Long, Z> terms, final int remaining, final int sum, final int length, final int first) {
      if (remaining == 1) {
        final long key = ((long) sum << 32) + length;
        terms.merge(key, Z.valueOf((length & 1) == 1 ? first : -first), Z::add);
        return;
      }
      for (final int f : divisors(remaining)) {
        if (f > 1 && f <= mLimit - sum && f <= remaining) {
          orderedFactors(terms, remaining / f, sum + f, length + 1, length == 0 ? Functions.BIG_OMEGA.i(f) : first);
        }
      }
    }

    private Z[] derivative(final int d) {
      return mLogDerivative.computeIfAbsent(d, k -> {
        final Z[] a = zeros(mLimit);
        final Map<Long, Z> terms = new HashMap<>();
        orderedFactors(terms, k, 0, 0, 0);
        for (final Map.Entry<Long, Z> entry : terms.entrySet()) {
          final int sum = (int) (entry.getKey() >>> 32);
          final int length = entry.getKey().intValue();
          for (int q = sum; q <= mLimit; ++q) {
            final Z weight = entry.getValue().multiply(Binomial.binomial(q - sum + length - 1, length - 1));
            final Z signed = ((q - sum) & 1) == 0 ? weight : weight.negate();
            for (int n = q; n <= mLimit; n += q) {
              a[n] = a[n].add(signed);
            }
          }
        }
        return a;
      });
    }

    private Z[] normalized(final int d) {
      final Z[] cached = mNormalized.get(d);
      if (cached != null) {
        return cached;
      }
      // Remove the distinct-part product. Grade the product marker d by
      // its number of prime factors, so the logarithmic derivative is integral.
      final Z[] a = derivative(d).clone();
      for (final int f : divisors(d)) {
        if (f > 1 && f < d) {
          final Z[] b = multiply(derivative(f), normalized(d / f));
          for (int n = 0; n <= mLimit; ++n) {
            a[n] = a[n].add(b[n]);
          }
        }
      }
      final int omega = Functions.BIG_OMEGA.i(d);
      for (int n = 0; n <= mLimit; ++n) {
        a[n] = a[n].divide(omega);
      }
      mNormalized.put(d, a);
      return a;
    }

    private Z[] complete(final int d) {
      final Z[] p = zeros(mLimit);
      for (int i = 0; i <= mLimit; ++i) {
        p[i] = Functions.DISTINCT_PARTITIONS.z(i);
      }
      return d == 1 ? p : multiply(p, normalized(d));
    }
  }

  /**
   * Count partitions of a given size with the fixed product.
   * @param n size
   * @return the count
   */
  public Z a(final long n) {
    if (n >= mCoefficients.length) {
      final int old = mCoefficients.length;
      final int limit = Math.max(Math.toIntExact(n), Math.addExact(old, old / 2));
      mCoefficients = new Series(limit).complete(mProduct);
    }
    return mCoefficients[Math.toIntExact(n)];
  }

  /**
   * Count partitions of a specified size with a specified product.
   * @param n size
   * @param product product of multiplicities
   * @return the count
   */
  public static Z count(final int n, final int product) {
    if (product < 1) {
      return Z.ZERO;
    }
    if (product == 1) {
      return Functions.DISTINCT_PARTITIONS.z(n);
    }
    if (product == n && Functions.BIG_OMEGA.i(n) == 1) {
      return Z.ONE;
    }
    final Z[] coefficients = new Series(n).normalized(product);
    Z result = Z.ZERO;
    // Fill the existing distinct-part cache in increasing index order.
    for (int k = 0; k <= n; ++k) {
      result = result.add(Functions.DISTINCT_PARTITIONS.z(k).multiply(coefficients[n - k]));
    }
    return result;
  }

  private static Z minimum(final Z[] divisors, final Z remaining, final int bound, final int part) {
    if (remaining.isOne()) {
      return Z.ZERO;
    }
    Z best = null;
    for (int k = bound; k > 0; --k) {
      final Z f = divisors[k];
      final Z[] qr = remaining.divideAndRemainder(f);
      if (qr[1].isZero()) {
        final Z rest = minimum(divisors, qr[0], k, part + 1);
        if (rest != null) {
          final Z size = f.multiply(part).add(rest);
          best = best == null ? size : best.min(size);
        }
      }
    }
    return best;
  }

  /**
   * Least size with a given product of multiplicities.
   * @param product positive target product
   * @return the least size
   */
  public static Z minimum(final Z product) {
    // Sort positive multiplicities decreasingly, and use the smallest part sizes.
    final Z[] divisors = Jaguar.factor(product).divisorsSorted();
    return minimum(divisors, product, divisors.length - 1, 1);
  }

  /**
   * Count partitions of a small integer simultaneously by all products.
   * @param n size
   * @return counts by product in increasing order
   */
  public static NavigableMap<Z, Z> distribution(final int n) {
    final NavigableMap<Z, Z> result = new TreeMap<>();
    if (n == 0) {
      result.put(Z.ONE, Z.ONE);
      return result;
    }
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      int run = 1;
      Z product = Z.ONE;
      for (int k = 1; k < p.length; ++k) {
        if (p[k] == p[k - 1]) {
          ++run;
        } else {
          product = product.multiply(run);
          run = 1;
        }
      }
      result.merge(product.multiply(run), Z.ONE, Z::add);
    }
    return result;
  }
}
