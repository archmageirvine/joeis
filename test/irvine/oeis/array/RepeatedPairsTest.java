package irvine.oeis.array;

import irvine.oeis.array.RepeatedPairs.Rule;
import junit.framework.TestCase;

/**
 * Test the strip transfer against binary boards.
 * @author Gregory Morse
 */
public class RepeatedPairsTest extends TestCase {

  private boolean valid(final int bits, final int start, final int step, final Rule rule) {
    final int triple = (1 << start) * (1 + (1 << step) + (1 << (2 * step)));
    return (bits & triple) != 0 && (bits & triple) != triple || rule.accepts(0, 0, 2);
  }

  public void testBoards() {
    for (final Rule rule : Rule.values()) {
      for (int w = 1; w <= 3; ++w) {
        int count = 0;
        for (int bits = 0; bits < 1 << (3 * w); ++bits) {
          boolean ok = true;
          for (int i = 0; i < w; ++i) {
            ok &= valid(bits, i, w, rule);
            if (w == 3) {
              ok &= valid(bits, 3 * i, 1, rule);
            }
          }
          if (ok) {
            ++count;
          }
        }
        final RepeatedPairs seq = new RepeatedPairs(w, 2, rule, rule);
        seq.next();
        seq.next();
        assertEquals(rule == Rule.WEAK || rule == Rule.INCREASING ? count : count / 2, seq.next().intValueExact());
      }
    }
  }
}
