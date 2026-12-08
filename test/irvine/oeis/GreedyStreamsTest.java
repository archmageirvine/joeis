package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the streaming rules with literal bounded enumeration.
 * @author Gregory Morse
 */
public class GreedyStreamsTest extends TestCase {

  public void testBitRules() {
    for (final boolean knight : new boolean[] {false, true}) {
      final Sequence seq = new GreedyBitConflictSequence(knight
        ? GreedyBitConflictSequence.Rule.KNIGHT : GreedyBitConflictSequence.Rule.DISJOINT);
      final Set<Integer> used = new HashSet<>();
      int previous = 0;
      int older = 0;
      for (int n = 0; n < 180; ++n) {
        int k = 0;
        if (knight) {
          while (used.contains(k) || ((k << 2) & previous) != 0 || (k & (previous << 2)) != 0
            || ((k << 1) & older) != 0 || (k & (older << 1)) != 0) {
            ++k;
          }
        } else if (n <= 2) {
          k = n;
        } else {
          while (used.contains(k) || (k & previous) != 0 || (k & older) == 0) {
            ++k;
          }
        }
        assertEquals(Z.valueOf(k), seq.next());
        used.add(k);
        older = previous;
        previous = k;
      }
    }
  }

  public void testCoprimeLag() {
    final Sequence seq = new GreedyCoprimeSequence(GreedyCoprimeSequence.Rule.SECOND_PREVIOUS,
      GreedyCoprimeSequence.Measure.TERM);
    final Set<Integer> used = new HashSet<>();
    int older = 0;
    int prev = 0;
    for (int n = 1; n <= 200; ++n) {
      int k = n <= 2 ? n : 1;
      if (n > 2) {
        while (used.contains(k) || Functions.GCD.i(k, older) != 1) {
          ++k;
        }
      }
      assertEquals(k, seq.next().intValueExact());
      used.add(k);
      older = prev;
      prev = k;
    }
  }

  public void testFrequencies() {
    final Sequence seq = new PreviousFrequencySequence();
    final Sequence freq = new PreviousFrequencySequence(true);
    final List<Integer> values = new ArrayList<>();
    for (int i = 0; i < 300; ++i) {
      final int next = i < 2 ? i
        : Collections.frequency(values, values.get(i - 1)) + Collections.frequency(values, values.get(i - 2));
      values.add(next);
      assertEquals(next, seq.next().intValueExact());
      assertEquals(Collections.frequency(values, next), freq.next().intValueExact());
    }
  }
}
