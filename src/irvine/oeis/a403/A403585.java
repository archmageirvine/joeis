package irvine.oeis.a403;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Pair;

/**
 * A403585 Number of permutations p of [n] such that p(i) + p(i+1) is squarefree for all i = 1..n-1.
 * @author Sean A. Irvine
 */
public class A403585 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    HashMap<Pair<Long, Integer>, Z> dp = new HashMap<>();
    for (int k = 0; k < mN; ++k) {
      dp.put(new Pair<>(1L << k, k), Z.ONE);
    }
    for (long w = 1; w < mN; ++w) {
      final HashMap<Pair<Long, Integer>, Z> next = new HashMap<>();
      for (final Map.Entry<Pair<Long, Integer>, Z> e : dp.entrySet()) {
        final long m = e.getKey().left();
        final int i = e.getKey().right();
        final Z c = e.getValue();
        for (int j = 0; j < mN; ++j) {
          if (((m >> j) & 1) == 0 && Predicates.SQUARE_FREE.is(i + j + 2)) {
            next.merge(new Pair<>(m | (1L << j), j), c, Z::add);
          }
        }
      }
      dp = next;
    }
    return Functions.SUM.z(dp.values());
  }
}
