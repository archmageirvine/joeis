package irvine.oeis.a157;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A157008 Four-digit primes that have at least 4 permutations (without leading zeros) that are primes.
 * @author Georg Fischer
 */
public class A157008 extends FiniteSequence {

  private static int[] terms() {
    final Map<Integer, List<Integer>> groups = new HashMap<>();
    for (int p = 1000; p < 10000; ++p) {
      if (Predicates.PRIME.is(p)) {
        groups.computeIfAbsent(Functions.DIGIT_SORT_DESCENDING.i(p), k -> new ArrayList<>()).add(p);
      }
    }
    return groups.values().stream().filter(g -> g.size() >= 4).mapToInt(g -> g.get(0)).sorted().toArray();
  }

  /** Construct the sequence. */
  public A157008() {
    super(1, FINITE, terms());
  }
}
