package irvine.oeis.a169;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169891 Number of numbers i in the range 1 &lt;= i &lt;= n such that there is a number j in the range 1 &lt;= j &lt;= n for which the carryless product i*j equals n.
 * @author Gregory Morse
 */
public class A169891 extends LambdaSequence {

  /** Statistics of the bounded carryless divisors. */
  protected enum Statistic {
    /** Number of divisors. */
    COUNT,
    /** Ordinary sum. */
    SUM,
    /** Carryless sum modulo 10. */
    CARRYLESS_SUM
  }

  static NavigableMap<Long, Long> divisors(final long n) {
    final Z target = Z.valueOf(n);
    final NavigableMap<Long, Long> divisors = new TreeMap<>();
    for (long i = 1; i <= n; ++i) {
      final Z a = Z.valueOf(i);
      for (long j = i; j <= n; ++j) {
        if (CarrylessDigitArithmetic.multiply(10, a, j).equals(target)) {
          divisors.merge(i, 1L, Long::sum);
          if (j != i) {
            divisors.merge(j, 1L, Long::sum);
          }
        }
      }
    }
    return divisors;
  }

  private static Z statistic(final long n, final boolean multiplicities, final Statistic statistic) {
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Long> e : divisors(n).entrySet()) {
      final long count = multiplicities ? e.getValue() : 1;
      final Z d = Z.valueOf(e.getKey());
      switch (statistic) {
        case SUM:
          total = total.add(d.multiply(count));
          break;
        case CARRYLESS_SUM:
          total = CarrylessDigitArithmetic.add(10, total, CarrylessDigitArithmetic.multiply(10, d, count % 10));
          break;
        default:
          total = total.add(count);
          break;
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A169891() {
    this(true, Statistic.COUNT);
  }

  /**
   * Choose a statistic of the bounded divisors.
   * @param multiplicities whether to count one divisor for each partner
   * @param statistic statistic to compute
   */
  protected A169891(final boolean multiplicities, final Statistic statistic) {
    super(1, n -> statistic(n, multiplicities, statistic));
  }
}
