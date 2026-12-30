package irvine.oeis.a336;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336571 Number of sets of divisors d|n, 1 &lt; d &lt; n, all belonging to A130091 (numbers with distinct prime multiplicities) and forming a divisibility chain.
 * @author Gregory Morse
 */
public class A336571 extends LambdaSequence {

  /** Construct the sequence. */
  public A336571() {
    super(1, n -> count(n, false));
  }

  // Add the endpoints 1 and n, regardless of the exponents of n.
  static Z count(final long n, final boolean maximal) {
    final long[] d = Arrays.stream(Jaguar.factor(n).divisorsSorted()).mapToLong(Z::longValue)
      .filter(k -> k == n || Predicates.DISTINCT_EXPONENTS.is(k)).toArray();
    final Z[] ways = new Z[d.length];
    ways[0] = Z.ONE;
    for (int j = 1; j < d.length; ++j) {
      ways[j] = Z.ZERO;
      for (int i = 0; i < j; ++i) {
        if (d[j] % d[i] == 0 && (!maximal || covers(d, i, j))) {
          ways[j] = ways[j].add(ways[i]);
        }
      }
    }
    return ways[d.length - 1];
  }

  private static boolean covers(final long[] d, final int i, final int j) {
    for (int k = i + 1; k < j; ++k) {
      if (d[k] % d[i] == 0 && d[j] % d[k] == 0) {
        return false;
      }
    }
    return true;
  }
}
