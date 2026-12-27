package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.function.LongFunction;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Divisor rows built from local restrictions, subset means, and partition blocks.
 * @author Gregory Morse
 */
public class DivisorCompanionRows extends DivisorRows {

  /**
   * Construct rows from their indices.
   * @param offset sequence offset
   * @param first first row index
   * @param row generator of one row
   */
  protected DivisorCompanionRows(final int offset, final long first, final LongFunction<Z[]> row) {
    super(offset, first, row);
  }

  protected static Z[] antidivisors(final long n) {
    final Z v = Z.valueOf(n);
    final Z twice = v.multiply2();
    final TreeSet<Z> row = new TreeSet<>();
    for (final Z d : divisors(twice.subtract(1))) {
      if (!d.isOne() && d.compareTo(v) < 0) {
        row.add(d);
      }
    }
    for (final Z d : divisors(twice.add(1))) {
      if (!d.isOne() && d.compareTo(v) < 0) {
        row.add(d);
      }
    }
    for (final Z d : divisors(twice)) {
      if (d.compareTo(v) < 0 && !v.mod(d).isZero()) {
        row.add(d);
      }
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] neither(final long n) {
    final Z v = Z.valueOf(n);
    final List<Z> row = new ArrayList<>();
    for (long k = 2; k < n; ++k) {
      if (n % k != 0 && !v.gcd(Z.valueOf(k)).isOne()) {
        row.add(Z.valueOf(k));
      }
    }
    return row.isEmpty() ? new Z[] {Z.ZERO} : row.toArray(new Z[0]);
  }

  protected static Z[] newton(final Z[] d) {
    final Z[] row = new Z[d.length];
    Z[] diffs = d;
    for (int k = 0; k < row.length; ++k) {
      row[k] = diffs[0];
      diffs = adjacent(diffs, (a, b) -> b.subtract(a));
    }
    return row;
  }

  protected static Z[] betweenPrimes(final long n, final boolean endpoint) {
    if (n == 0) {
      return endpoint ? new Z[] {Z.ONE, Z.TWO} : new Z[] {Z.ONE};
    }
    final Z p = Functions.PRIME.z(n);
    final Z q = Functions.NEXT_PRIME.z(p);
    final List<Z> row = new ArrayList<>(Arrays.asList(divisors(n)));
    for (Z k = p; k.compareTo(q) < (endpoint ? 1 : 0); k = k.add(1)) {
      row.add(k);
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] exponentRows(final long n, final boolean exponential) {
    final FactorSequence fs = Jaguar.factor(n);
    List<Z> row = new ArrayList<>();
    row.add(Z.ONE);
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      final List<Z> next = new ArrayList<>();
      if (exponential) {
        for (final Z k : divisors(e)) {
          if (Z.valueOf(e).divide(k).gcd(k).isOne()) {
            final Z power = p.pow(k);
            for (final Z v : row) {
              next.add(v.multiply(power));
            }
          }
        }
      } else {
        Z power = Z.ONE;
        for (int k = 0; k <= e; ++k) {
          if (2 * k != e) {
            for (final Z v : row) {
              next.add(v.multiply(power));
            }
          }
          power = power.multiply(p);
        }
      }
      row = next;
    }
    row.sort(null);
    return row.toArray(new Z[0]);
  }

  protected static Z[] reciprocalPrefix(final long n) {
    final Z[] d = divisors(n);
    if (n == 1) {
      return d;
    }
    Q sum = Q.ONE;
    for (int k = 1; k < d.length; ++k) {
      sum = sum.add(new Q(Z.ONE, d[k]));
      if (sum.isInteger()) {
        return Arrays.copyOf(d, k + 1);
      }
    }
    return new Z[0];
  }

  protected static Z[] means(final long n) {
    final Z[] d = divisors(n);
    final List<NavigableSet<Z>> sums = new ArrayList<>();
    for (int k = 0; k <= d.length; ++k) {
      sums.add(new TreeSet<>());
    }
    sums.get(0).add(Z.ZERO);
    for (int k = 0; k < d.length; ++k) {
      for (int j = k; j >= 0; --j) {
        for (final Z a : sums.get(j)) {
          sums.get(j + 1).add(a.add(d[k]));
        }
      }
    }
    final TreeSet<Z> row = new TreeSet<>();
    for (int k = 2; k <= d.length; ++k) {
      for (final Z s : sums.get(k)) {
        if (s.mod(k) == 0) {
          row.add(s.divide(k));
        }
      }
    }
    return row.isEmpty() ? new Z[] {Z.ZERO} : row.toArray(new Z[0]);
  }

  protected static Z[] unitaryDiagonal(final long n) {
    final Z[] row = new Z[Math.toIntExact(n + 1)];
    for (int k = 0; k < row.length; ++k) {
      final Z v = Z.valueOf(n + 1 - k);
      Z sum = Z.ZERO;
      for (final Z d : divisors(v)) {
        if (d.gcd(v.divide(d)).isOne()) {
          sum = sum.add(d.pow(k));
        }
      }
      row[k] = sum;
    }
    return row;
  }

  protected static Z[] sigmaPreimages(final long n, final boolean divides) {
    final List<Z> row = new ArrayList<>();
    for (long k = 1; k <= n; ++k) {
      final Z sigma = Functions.SIGMA1.z(k);
      if (divides ? Z.valueOf(n).mod(sigma).isZero() : sigma.equals(Z.valueOf(n))) {
        row.add(Z.valueOf(k));
      }
    }
    return row.isEmpty() ? new Z[] {Z.ZERO} : row.toArray(new Z[0]);
  }

  protected static Z[] partitionBlocks(final long n, final boolean reverse, final boolean scale) {
    final List<Z> row = new ArrayList<>();
    for (long k = 0; k < n; ++k) {
      final long v = reverse ? n - k : k + 1;
      final Z p = Functions.PARTITIONS.z(n - v);
      final Z[] d = divisors(v);
      if (scale) {
        for (final Z a : d) {
          row.add(a.multiply(p));
        }
      } else {
        for (int j = 0; j < p.intValueExact(); ++j) {
          row.addAll(Arrays.asList(d));
        }
      }
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] partitionRankRow(final long n, final boolean cumulative) {
    final List<Z> row = new ArrayList<>();
    for (long k = cumulative ? 1 : n; k <= n; ++k) {
      for (long j = 0; j < k; ++j) {
        final Z p = Functions.PARTITIONS.z(j);
        final Z before = j == 0 ? Z.ZERO : Functions.PARTITIONS.z(j - 1);
        final int multiplicity = p.subtract(before).intValueExact();
        if (multiplicity != 0) {
          final Z[] d = divisors(k - j);
          for (int m = 0; m < multiplicity; ++m) {
            row.addAll(Arrays.asList(d));
          }
        }
      }
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] middleZeros(final long n) {
    final Z v = Z.valueOf(n);
    final Z[] row = divisors(v);
    for (int k = 0; k < row.length; ++k) {
      final Z d = row[k];
      final Z q = v.divide(d);
      if (d.multiply2().compareTo(q) >= 0 && d.compareTo(q.multiply2()) < 0) {
        row[k] = Z.ZERO;
      }
    }
    return row;
  }

  protected static Z[] tauOrbit(final long n) {
    final List<Z> row = new ArrayList<>();
    Z v = Z.valueOf(n);
    row.add(v);
    while (v.compareTo(Z.TWO) > 0) {
      v = Functions.SIGMA0.z(v);
      row.add(v);
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] adjacentRatio(final long n, final int mode) {
    final Z[] d = divisors(n);
    final List<Z> row = new ArrayList<>();
    for (int k = 0; k < d.length; ++k) {
      final boolean close = k > 0 && d[k].compareTo(d[k - 1].multiply2()) < 0;
      if (mode == 0 && !close && d[k].isOdd() || mode == 1 && !close
        || mode == 2 && close || mode == 3 && close && d[k].isOdd()) {
        row.add(d[k]);
      }
    }
    return row.isEmpty() ? new Z[] {Z.ZERO} : row.toArray(new Z[0]);
  }

  /**
   * Test whether each prime factor occurs at least twice.
   * @param n positive integer
   * @return true for powerful numbers
   */
  public static boolean powerful(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      if (fs.getExponent(p) == 1) {
        return false;
      }
    }
    return true;
  }

  protected static Z[] conjugateSums(final long n) {
    final Z[] d = divisors(n);
    final Z[] row = new Z[d.length];
    for (int k = 0; k < d.length; ++k) {
      row[k] = d[k].add(d[d.length - 1 - k]);
    }
    return row;
  }
}
