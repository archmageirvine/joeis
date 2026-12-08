package irvine.oeis;

import java.util.BitSet;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the exact temporal block solver against literal light cones.
 * @author Gregory Morse
 */
public class TemporalBlockSequenceTest extends TestCase {

  private static BitSet traces(final int rule, final int n) {
    final BitSet found = new BitSet(1 << n);
    for (int initial = 0; initial < 1 << (2 * n - 1); ++initial) {
      int row = initial;
      int trace = 0;
      for (int width = 2 * n - 1; width > 0; width -= 2) {
        trace = (trace << 1) | (row >>> (width / 2) & 1);
        int next = 0;
        for (int j = 0; j < width - 2; ++j) {
          next |= (rule >>> (row >>> j & 7) & 1) << j;
        }
        row = next;
      }
      found.set(trace);
    }
    return found;
  }

  public void testLiteralCones() {
    for (final int rule : new int[] {0, 41, 90, 110, 204}) {
      final Sequence seq = new TemporalBlockSequence(1, rule);
      BitSet previous = new BitSet(1);
      previous.set(0);
      for (int n = 1; n <= 8; ++n) {
        final BitSet current = traces(rule, n);
        final int mask = (1 << (n - 1)) - 1;
        int excluded = 0;
        for (int v = 0; v < 1 << n; ++v) {
          if (!current.get(v) && previous.get(v >>> 1) && previous.get(v & mask)) {
            ++excluded;
          }
        }
        assertEquals(Z.valueOf(excluded), seq.next());
        previous = current;
      }
    }
  }
}
