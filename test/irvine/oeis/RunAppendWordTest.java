package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a306.RunAppendWord;
import irvine.oeis.a376.A376198;
import irvine.oeis.a376.A376201;
import junit.framework.TestCase;

/**
 * Check the compressed run append and prime/composite fixed-point jumps.
 * @author Gregory Morse
 */
public class RunAppendWordTest extends TestCase {

  public void testLiteralGenerations() {
    final RunAppendWord word = new RunAppendWord();
    final ArrayList<Integer> literal = new ArrayList<>(List.of(1));
    int appended = 1;
    for (int generation = 1; generation <= 18; ++generation) {
      assertEquals(Z.valueOf(literal.size()), word.length(false));
      assertEquals(Z.valueOf(appended), word.length(true));
      assertEquals(Z.valueOf(literal.get(literal.size() - 1)), word.last());
      final List<Integer> runs = new ArrayList<>();
      final int[] occurrences = new int[10];
      int count = 0;
      Integer last = null;
      for (int k = 0; k < literal.size(); ++k) {
        final Integer t = literal.get(k);
        assertEquals(Z.valueOf(t), word.entry(Z.valueOf(k + 1)));
        assertEquals(Z.valueOf(k + 1), word.position(Z.valueOf(t), Z.valueOf(++occurrences[t])));
        if (last == null || !last.equals(t)) {
          if (count != 0) {
            runs.add(count);
          }
          last = t;
          count = 0;
        }
        ++count;
      }
      runs.add(count);
      for (int t = 1; t < occurrences.length; ++t) {
        final int value = t;
        assertEquals(Z.valueOf(occurrences[t]), word.occurrences(Z.valueOf(t), false));
        assertEquals(Z.valueOf(runs.stream().filter(r -> r == value).count()), word.occurrences(Z.valueOf(t), true));
      }
      word.advance();
      literal.addAll(runs);
      appended = runs.size();
    }
  }

  public void testFixedPointJumps() {
    final A376198 slow = new A376198();
    final A376201 fast = new A376201();
    long k = 0;
    for (int j = 0; j < 65; ++j) {
      while (!slow.next().equals(Z.valueOf(++k))) {
        // Check the previous streaming rule, not the boundary formula.
      }
      assertEquals(Z.valueOf(k), fast.next());
    }
  }
}
