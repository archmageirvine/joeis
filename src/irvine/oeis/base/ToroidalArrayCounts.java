package irvine.oeis.base;

import java.util.function.IntFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000670;

/**
 * Translation orbits of positive integral or normalized rectangular arrays.
 * @author Gregory Morse
 */
public final class ToroidalArrayCounts {

  private static final A000670 ORDERED_PARTITIONS = new A000670();

  private ToroidalArrayCounts() { }

  private static Z primitive(final Z[] primes, final int k, final int n, final int m, final int order, final IntFunction<Z> fixed) {
    if (k == primes.length) {
      return fixed.apply(order);
    }
    final int p = primes[k].intValueExact();
    final int line = order * p;
    final Z keep = primitive(primes, k + 1, n, m, order, fixed);
    final Z subtract = primitive(primes, k + 1, n, m, line, fixed);
    if (n % p == 0 && m % p == 0) {
      // Only elementary abelian p-subgroups contribute to the subgroup
      // lattice Moebius inversion: p+1 lines and one plane in rank two.
      return keep.subtract(subtract.multiply(p + 1L)).add(primitive(primes, k + 1, n, m, line * p, fixed).multiply(p));
    }
    return keep.subtract(subtract);
  }

  private static Z sumFixed(final int n, final int m, final IntFunction<Z> fixed) {
    Z sum = Z.ZERO;
    for (final Z a : Jaguar.factor(n).divisors()) {
      for (final Z b : Jaguar.factor(m).divisors()) {
        sum = sum.add(fixed.apply(Functions.LCM.i(a, b)).multiply(Functions.PHI.z(a)).multiply(Functions.PHI.z(b)));
      }
    }
    return sum;
  }

  private static Z normalized(final int area, final int order) {
    // Canonical surjections on the cell orbits are ordered set partitions.
    return ORDERED_PARTITIONS.a(area / order);
  }

  /**
   * Count arrays whose set of entries is an initial positive interval.
   * @param size number of cells
   * @param primitive require trivial translation stabilizer
   * @param orbits count classes rather than labeled arrays
   * @return count summed over ordered rectangle shapes
   */
  public static Z normalized(final int size, final boolean primitive, final boolean orbits) {
    if (size == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    final Z[] primes = Jaguar.factor(size).toZArray();
    for (final Z div : Jaguar.factor(size).divisors()) {
      final int n = div.intValueExact();
      final int m = size / n;
      final IntFunction<Z> fixed = order -> normalized(size, order);
      sum = sum.add(primitive ? primitive(primes, 0, n, m, 1, fixed) : sumFixed(n, m, fixed));
    }
    return orbits ? sum.divide(size) : sum;
  }

  /**
   * Count positive arrays of a prescribed sum.
   * @param weight sum of the entries
   * @param primitive require trivial translation stabilizer
   * @param orbits count classes rather than labeled arrays
   * @return count summed over ordered rectangle shapes
   */
  public static Z positive(final int weight, final boolean primitive, final boolean orbits) {
    if (weight == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int size = 1; size <= weight; ++size) {
      final int area = size;
      final Z[] primes = Jaguar.factor(area).toZArray();
      final IntFunction<Z> fixed = d -> weight % d == 0 ? Binomial.binomial(weight / d - 1, area / d - 1) : Z.ZERO;
      Z rectangleSum = Z.ZERO;
      for (final Z div : Jaguar.factor(area).divisors()) {
        final int n = div.intValueExact();
        rectangleSum = rectangleSum.add(primitive ? primitive(primes, 0, n, area / n, 1, fixed) : sumFixed(n, area / n, fixed));
      }
      sum = sum.add(orbits ? rectangleSum.divide(area) : rectangleSum);
    }
    return sum;
  }
}
