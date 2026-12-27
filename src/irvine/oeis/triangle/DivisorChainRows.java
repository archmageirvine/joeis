package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.LongFunction;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Divisor lattice rows and related partitions.
 * @author Gregory Morse
 */
public class DivisorChainRows extends DivisorRows {

  /**
   * Construct rows from their indices.
   * @param offset sequence offset
   * @param row generator of one row
   */
  protected DivisorChainRows(final int offset, final LongFunction<Z[]> row) {
    super(offset, 1, row);
  }

  /**
   * Constraints on divisor chains.
   */
  protected enum Chain {
    ENDPOINTS, START, ANY
  }

  protected static Z[] strictDivisors(final long n, final boolean superior) {
    return filter(divisors(n), k -> superior ? k.longValueExact() > n / k.longValueExact()
      : k.longValueExact() < n / k.longValueExact());
  }

  protected static Z[] abundanceOrder(final long n) {
    final int size = Math.toIntExact(n);
    final Z[] row = new Z[size];
    final Q[] ratio = new Q[size];
    for (int k = 0; k < size; ++k) {
      row[k] = Z.valueOf(k + 1L);
      ratio[k] = new Q(Functions.SIGMA1.z(row[k]), row[k]);
    }
    Arrays.sort(row, Comparator.comparing(k -> ratio[k.intValue() - 1]));
    return row;
  }

  protected static Z[] divisibility(final long n, final boolean minimum) {
    Z lcm = Z.ONE;
    for (long k = 2; k <= n; ++k) {
      lcm = lcm.lcm(Z.valueOf(k));
    }
    final Z[] row = new Z[Math.toIntExact(n)];
    if (!minimum) {
      Arrays.fill(row, Z.ZERO);
    }
    for (final Z g : divisors(lcm)) {
      int count = 0;
      for (long k = 1; k <= n; ++k) {
        if (g.mod(k) == 0) {
          ++count;
        }
      }
      if (minimum) {
        while (count > 0 && row[count - 1] == null) {
          row[--count] = g;
        }
      } else {
        row[count - 1] = row[count - 1].add(Functions.PHI.z(lcm.divide(g)));
      }
    }
    return row;
  }

  protected static Z[] primitivePartitions(final long n, final boolean distinct) {
    final Z[] d = divisors(n);
    final Z[] row = new Z[d.length];
    for (int k = 0; k < d.length; ++k) {
      final long m = n / d[k].longValueExact();
      Z total = Z.ZERO;
      for (final Z q : divisors(m)) {
        final int u = Functions.MOBIUS.i(q);
        if (u != 0) {
          final long v = m / q.longValueExact();
          final Z count = distinct ? Functions.DISTINCT_PARTITIONS.z(v) : Functions.PARTITIONS.z(v);
          total = total.signedAdd(u > 0, count);
        }
      }
      row[k] = total;
    }
    return row;
  }

  protected static Z[] chains(final long n, final Chain chain) {
    final List<Integer> exponents = new ArrayList<>();
    if (chain == Chain.ENDPOINTS) {
      final Fast primes = new Fast();
      for (long p = 2; p <= n; p = primes.nextPrime(p)) {
        int e = 0;
        for (long q = n / p; q > 0; q /= p) {
          e = Math.addExact(e, Math.toIntExact(q));
        }
        exponents.add(e);
      }
    } else {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        exponents.add(fs.getExponent(p));
      }
    }
    final int omega = exponents.stream().mapToInt(Integer::intValue).sum();
    final Z[] row = new Z[omega + (chain == Chain.ANY ? 2 : 1)];
    row[0] = chain == Chain.ENDPOINTS && omega != 0 ? Z.ZERO : Z.ONE;
    // Recover strict chains from weak chains by removing choices of repetitions.
    for (int k = 1; k < row.length; ++k) {
      Z count = Z.ONE;
      for (final int e : exponents) {
        count = count.multiply(Binomial.binomial((long) e + k - (chain == Chain.ENDPOINTS ? 1 : 0), e));
      }
      for (int j = chain == Chain.ANY ? 1 : 0; j < k; ++j) {
        final Z mult = chain == Chain.ANY ? Binomial.binomial(k - 1, j - 1) : Binomial.binomial(k, j);
        count = count.subtract(mult.multiply(row[j]));
      }
      row[k] = count;
    }
    return row;
  }
}
