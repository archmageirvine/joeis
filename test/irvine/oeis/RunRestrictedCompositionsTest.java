package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the formal run-count recurrence to exhaustive cut masks.
 * @author Gregory Morse
 */
public class RunRestrictedCompositionsTest extends TestCase {

  private static Z weight(final int n, final int mask, final RunRestrictedCompositions.RunWeight rule) {
    int from = 0;
    int previous = 0;
    int length = 0;
    Z total = Z.ONE;
    for (int pos = 1; pos <= n; ++pos) {
      if (pos == n || (mask & (1 << (pos - 1))) != 0) {
        final int part = pos - from;
        if (part != previous) {
          if (length != 0) {
            total = total.multiply(rule.count(previous, length));
          }
          previous = part;
          length = 0;
        }
        ++length;
        from = pos;
      }
    }
    return total.multiply(rule.count(previous, length));
  }

  private static void check(final RunRestrictedCompositions.RunWeight rule, final int offset) {
    final Sequence seq = new RunRestrictedCompositions(offset, rule);
    if (offset == 0) {
      assertEquals(Z.ONE, seq.next());
    }
    for (int n = 1; n <= 12; ++n) {
      Z total = Z.ZERO;
      for (int mask = 0; mask < 1 << (n - 1); ++mask) {
        total = total.add(weight(n, mask, rule));
      }
      assertEquals(total, seq.next());
    }
  }

  public void testAllowedLengths() {
    check((p, k) -> k == 1 ? Z.ONE : Z.ZERO, 0);
    check((p, k) -> k == 2 || k == 3 ? Z.ONE : Z.ZERO, 0);
    check((p, k) -> p > 1 && k > 1 ? Z.ONE : Z.ZERO, 1);
  }

  public void testDecoratedRuns() {
    check((p, k) -> Z.valueOf(k + 1), 0);
    check((p, k) -> k == p ? Z.ZERO : Z.ONE, 0);
  }
}
