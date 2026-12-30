package irvine.oeis.a242;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Pair;

/**
 * A242106 Number T(n,k) of inequivalent n X n matrices using exactly k different symbols, where equivalence means permutations of rows or columns or the symbol set; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n^2, read by rows.
 * @author Gregory Morse
 */
public class A242106 extends Sequence0 {

  private Z[] mRow = new Z[0];
  private int mN = -1;
  private int mK = 0;

  // A cycle of cells joins an existing orbit of blocks (one choice per
  // starting block), or starts a new orbit whose size divides the cycle length.
  private static Map<List<Integer>, Z> extend(final Map<List<Integer>, Z> states, final int length) {
    final Map<List<Integer>, Z> next = new HashMap<>();
    for (final Map.Entry<List<Integer>, Z> e : states.entrySet()) {
      int choices = 0;
      for (final int d : e.getKey()) {
        if (length % d == 0) {
          choices += d;
        }
      }
      if (choices != 0) {
        next.merge(e.getKey(), e.getValue().multiply(choices), Z::add);
      }
      for (int d = 1; d <= length; ++d) {
        if (length % d == 0) {
          final List<Integer> key = new ArrayList<>(e.getKey());
          key.add(d);
          Collections.sort(key);
          next.merge(key, e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  /**
   * Count matrix orbits by the exact number of symbols used.
   * @param n side length
   * @return counts indexed by number of symbols
   */
  public static Z[] row(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    final Z[] counts = new Z[n * n + 1];
    Arrays.fill(counts, Z.ZERO);
    final Z order = Functions.FACTORIAL.z(n).square();
    final CycleIndex s = SymmetricGroup.create(n).cycleIndex();
    for (final MultivariateMonomial m : s.op(HararyMultiply.OP, s).values()) {
      Map<List<Integer>, Z> states = Collections.singletonMap(Collections.emptyList(), m.getCoefficient().multiply(order).toZ());
      for (final Map.Entry<Pair<String, Integer>, Z> e : m.entrySet()) {
        for (int j = 0; j < e.getValue().intValueExact(); ++j) {
          states = extend(states, e.getKey().right());
        }
      }
      for (final Map.Entry<List<Integer>, Z> e : states.entrySet()) {
        final int k = e.getKey().stream().mapToInt(Integer::intValue).sum();
        counts[k] = counts[k].add(e.getValue());
      }
    }
    for (int k = 0; k < counts.length; ++k) {
      counts[k] = counts[k].divide(order);
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = row(++mN);
      mK = 0;
    }
    return mRow[mK++];
  }
}
