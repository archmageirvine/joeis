package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import junit.framework.TestCase;

/**
 * Test multiset counts against direct enumeration in increasing order.
 * @author Gregory Morse
 */
public class SymmetricZeroSumArrayTest extends TestCase {

  private long count(final Rule rule, final int radius, final int left, final int min, final int sum) {
    if (left == 0) {
      return sum == 0 ? 1 : 0;
    }
    long total = 0;
    for (int x = min; x <= radius; ++x) {
      if (x != 0 || rule != Rule.NONZERO_DISTINCT) {
        final int value = rule == Rule.SIGNED_SQUARES ? x * Math.abs(x) : x;
        final int limit = rule == Rule.TWICE ? 2 : rule == Rule.DISTINCT || rule == Rule.NONZERO_DISTINCT ? 1 : left;
        for (int copies = 1; copies <= Math.min(left, limit); ++copies) {
          total += count(rule, radius, left - copies, x + 1, sum + copies * value);
        }
      }
    }
    return total;
  }

  public void testSmall() {
    for (final Rule rule : Rule.values()) {
      final SymmetricZeroSumArray array = new SymmetricZeroSumArray(rule);
      for (int n = 1; n <= 6; ++n) {
        for (int k = 1; k <= 3; ++k) {
          final int r = n + k - 2;
          assertEquals(Z.valueOf(count(rule, r, n, -r, 0)), array.matrixElement(n, k));
        }
      }
    }
  }
}
