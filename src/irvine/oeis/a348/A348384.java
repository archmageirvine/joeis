package irvine.oeis.a348;

import java.util.ArrayList;
import java.util.List;
import java.util.NavigableSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.BoundedHeinzSequence;

/**
 * A348384 Heinz numbers of integer partitions whose length is 2/3 their sum.
 * @author Gregory Morse
 */
public class A348384 extends BoundedHeinzSequence {

  private static void search(final List<Z> generators, final int start, final Z n,
                             final Z lower, final Z upper, final NavigableSet<Z> results) {
    if (n.compareTo(lower) > 0) {
      results.add(n);
    }
    for (int k = start; k < generators.size(); ++k) {
      final Z candidate = n.multiply(generators.get(k));
      if (candidate.compareTo(upper) > 0) {
        break;
      }
      search(generators, k, candidate, lower, upper, results);
    }
  }

  @Override
  protected void collect(final Z lower, final Z upper, final NavigableSet<Z> results) {
    // Each part k >= 2 requires 2*k-3 copies of part 1 to balance 2*sum = 3*length.
    final List<Z> generators = new ArrayList<>();
    for (int k = 2; ; ++k) {
      final Z generator = Functions.PRIME.z(k).shiftLeft(2L * k - 3);
      if (generator.compareTo(upper) > 0) {
        break;
      }
      generators.add(generator);
    }
    search(generators, 0, Z.ONE, lower, upper, results);
  }
}
