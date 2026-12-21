package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;

import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Distribution of a statistic under the recursive construction of deco polyominoes.
 * @author Gregory Morse
 */
public class DecoPolyominoTriangle extends LambdaTable {

  /** Update the statistic given the auxiliary state, old value and new column length. */
  @FunctionalInterface
  protected interface Statistic {
    int update(int state, int value, int length);
  }

  private static BiFunction<Integer, Integer, Z> counts(final int state, final int value, final IntBinaryOperator transition, final Statistic statistic) {
    final List<Map<Integer, Z>> rows = new ArrayList<>();
    rows.add(Collections.singletonMap(0, Z.ONE));
    rows.add(Collections.singletonMap(value, Z.ONE));
    return new BiFunction<>() {
      private Map<Pair<Integer, Integer>, Z> mCounts = Collections.singletonMap(new Pair<>(state, value), Z.ONE);

      @Override
      public Z apply(final Integer n, final Integer k) {
        while (rows.size() <= n) {
          final Map<Pair<Integer, Integer>, Z> next = new HashMap<>();
          final Map<Integer, Z> row = new HashMap<>();
          for (final Map.Entry<Pair<Integer, Integer>, Z> e : mCounts.entrySet()) {
            final int s = e.getKey().left();
            // Length zero extends the first column downwards; otherwise prepend a column.
            for (int j = 0; j < rows.size(); ++j) {
              final int v = statistic.update(s, e.getKey().right(), j);
              next.merge(new Pair<>(transition.applyAsInt(s, j), v), e.getValue(), Z::add);
              row.merge(v, e.getValue(), Z::add);
            }
          }
          mCounts = next;
          rows.add(row);
        }
        return rows.get(n).getOrDefault(k, Z.ZERO);
      }
    };
  }

  protected DecoPolyominoTriangle(final int offset, final Function<Integer, Integer[]> range, final int state, final int value, final IntBinaryOperator transition, final Statistic statistic) {
    super(offset, offset, range, counts(state, value, transition, statistic));
  }
}
