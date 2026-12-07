package irvine.oeis.a374;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A374209 Number of terms in Zeckendorf representation needed to write A113177(n), where A113177 is fully additive with a(p) = Fibonacci(p).
 * @author Gregory Morse
 */
public class A374209 extends Sequence1 {

  private long mN = 0;

  private static void remove(final Map<Z, Integer> counts, final Z index, final int count) {
    final int left = counts.get(index) - count;
    if (left == 0) {
      counts.remove(index);
    } else {
      counts.put(index, left);
    }
  }

  @Override
  public Z next() {
    final FactorSequence factors = Jaguar.factor(++mN);
    final NavigableMap<Z, Integer> counts = new TreeMap<>();
    for (final Z p : factors.toZArray()) {
      counts.put(p, factors.getExponent(p));
    }
    while (true) {
      Z duplicate = null;
      Z adjacent = null;
      Z previous = null;
      for (final Map.Entry<Z, Integer> entry : counts.entrySet()) {
        final Z index = entry.getKey();
        if (entry.getValue() > 1) {
          duplicate = index;
          break;
        }
        if (previous != null && previous.add(1).equals(index)) {
          adjacent = previous;
          break;
        }
        previous = index;
      }
      // Each carry introduces a larger index and preserves the Fibonacci sum.
      if (duplicate != null) {
        remove(counts, duplicate, 2);
        counts.merge(duplicate.add(1), 1, Integer::sum);
        // 2 F(2) = F(3); F(1) is written as F(2).
        if (duplicate.compareTo(Z.TWO) > 0) {
          counts.merge(duplicate.subtract(2).max(Z.TWO), 1, Integer::sum);
        }
      } else if (adjacent != null) {
        remove(counts, adjacent, 1);
        remove(counts, adjacent.add(1), 1);
        counts.merge(adjacent.add(2), 1, Integer::sum);
      } else {
        return Z.valueOf(counts.size());
      }
    }
  }
}
