package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.recur.ComplementaryColumns;
import irvine.oeis.recur.ComplementaryColumns.Rule;
import junit.framework.TestCase;

/**
 * Check disjointness and coverage of the complementary systems.
 * @author Gregory Morse
 */
public class ComplementaryColumnsTest extends TestCase {

  public void testPartitions() {
    for (final Rule rule : Rule.values()) {
      final Sequence[] columns = new Sequence[rule == Rule.FOUR ? 5 : rule == Rule.THREE ? 4 : 3];
      for (int j = 0; j < columns.length; ++j) {
        columns[j] = new ComplementaryColumns(rule, j) { };
      }
      final Set<Z> used = new HashSet<>();
      for (int n = 1; n <= 100; ++n) {
        for (final Sequence column : columns) {
          assertTrue(rule.toString(), used.add(column.next()));
        }
        assertTrue(used.contains(Z.valueOf(n)));
      }
    }
  }
}
