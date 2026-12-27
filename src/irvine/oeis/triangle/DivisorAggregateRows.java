package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.LongFunction;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Divisor tables formed by applying row transforms and pair operations.
 * @author Gregory Morse
 */
public class DivisorAggregateRows extends DivisorRows {

  /**
   * Construct rows from their indices.
   * @param offset sequence offset
   * @param first first row index
   * @param row generator of one row
   */
  protected DivisorAggregateRows(final int offset, final long first, final LongFunction<Z[]> row) {
    super(offset, first, row);
  }

  protected static Z[] map(final Z[] row, final Function<Z, Z> f) {
    return Arrays.stream(row).map(f).toArray(Z[]::new);
  }

  protected static Z[] divisorThresholds(final long n) {
    final Z[] d = divisors(n);
    final Z[] row = new Z[Math.toIntExact(n)];
    int j = 0;
    for (int k = 0; k < row.length; ++k) {
      while (d[j].compareTo(Z.valueOf(k + 1L)) < 0) {
        ++j;
      }
      row[k] = Z.valueOf(d.length - j);
    }
    return row;
  }

  protected static Z[] sortedByTau(final long n) {
    final Z[] row = new Z[Math.toIntExact(n)];
    final int[] tau = new int[row.length];
    for (int k = 0; k < row.length; ++k) {
      row[k] = Z.valueOf(k + 1L);
      tau[k] = Functions.SIGMA0.i(row[k]);
    }
    Arrays.sort(row, Comparator.comparingInt(k -> tau[k.intValue() - 1]));
    return row;
  }

  protected static Z[] coprimeToTau(final long n) {
    final Z[] row = new Z[Math.toIntExact(n)];
    final Z t = Functions.SIGMA0.z(n);
    int j = 0;
    for (long k = 1; j < row.length; ++k) {
      final Z v = Z.valueOf(k);
      if (v.gcd(t).isOne()) {
        row[j++] = v;
      }
    }
    return row;
  }

  protected static Z[] pairedSums(final long n, final boolean increasing) {
    final Z[] d = divisors(n);
    final Z[] row = new Z[(d.length + 1) / 2];
    for (int k = 0; k < row.length; ++k) {
      final int j = d.length - 1 - k;
      row[k] = k == j && !increasing ? d[k] : d[k].add(d[j]);
    }
    return increasing ? reverse(row) : row;
  }

  protected static Z[] markNearSquare(final long n, final long value) {
    final Z[] d = divisors(n);
    final Z[] row = new Z[Z.valueOf(n).sqrt().intValueExact()];
    Arrays.fill(row, Z.ZERO);
    row[d[(d.length - 1) / 2].intValueExact() - 1] = Z.valueOf(value);
    return row;
  }

  protected static Z[] exponentialDivisors(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    List<Z> row = List.of(Z.ONE);
    for (final Z p : fs.toZArray()) {
      final List<Z> next = new ArrayList<>();
      for (final Z e : divisors(fs.getExponent(p))) {
        final Z power = p.pow(e.intValueExact());
        for (final Z z : row) {
          next.add(z.multiply(power));
        }
      }
      row = next;
    }
    if (row.size() > 1) {
      row.sort(null);
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] divisorMultipleRow(final long n) {
    final List<Z> row = new ArrayList<>();
    for (long k = 1; k <= n; ++k) {
      row.addAll(Arrays.asList(proper(divisors(k))));
      for (long j = 2 * k; j <= n; j += k) {
        row.add(Z.valueOf(j));
      }
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] differenceSummary(final long n, final boolean absolute, final int kind) {
    Z[] d = divisors(n);
    final Z[] sums = new Z[d.length];
    Arrays.fill(sums, Z.ZERO);
    Z sum = Z.ZERO;
    for (int level = 0; d.length > 0; ++level) {
      for (int k = 0; k < d.length; ++k) {
        if (kind == 1 && (level != 0 || !absolute)) {
          sum = sum.add(d[k]);
        } else if (kind >= 2) {
          final int j = kind == 2 ? level : kind == 3 ? level + k : k;
          sums[j] = sums[j].add(d[k]);
        }
      }
      if (kind == 0 && d.length == 1) {
        return d;
      }
      d = adjacent(d, (a, b) -> absolute ? b.subtract(a).abs() : b.subtract(a));
    }
    return kind == 1 ? new Z[] {sum} : sums;
  }
}
