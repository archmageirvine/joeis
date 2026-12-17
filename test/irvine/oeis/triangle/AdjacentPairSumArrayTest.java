package irvine.oeis.triangle;

import java.util.function.Function;
import java.util.function.IntBinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.triangle.AdjacentPairSumArray.Rule;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class AdjacentPairSumArrayTest extends TestCase {

  private long brute(final IntBinaryOperator op, final boolean zero, final int k, final int length, final int prev, final int sum) {
    if (length == 0) {
      return sum == 0 ? 1 : 0;
    }
    long count = 0;
    for (int j = -k; j <= k; ++j) {
      if (zero || j != 0) {
        count += brute(op, zero, k, length - 1, j, prev > k ? 0 : sum + op.applyAsInt(prev, j));
      }
    }
    return count;
  }

  private void check(final Rule rule, final IntBinaryOperator op) {
    final AdjacentPairSumArray seq = new AdjacentPairSumArray(rule);
    for (int k = 1; k <= 3; ++k) {
      final Function<Long, Z> column = seq.fixedBound(k);
      for (final int n : new int[] {1, 2, 3, 4, 2}) {
        final long count = brute(op, rule == Rule.PRODUCT, k, n + (rule == Rule.NONZERO_PRODUCT ? 2 : 1), k + 1, 0);
        final Z expected = Z.valueOf(rule == Rule.REMAINDER ? count / 4 : count);
        assertEquals(expected, seq.matrixElement(n, k));
        assertEquals(expected, column.apply((long) n));
      }
    }
  }

  public void testSmall() {
    check(Rule.PRODUCT, (a, b) -> a * b);
    check(Rule.NONZERO_PRODUCT, (a, b) -> a * b);
    check(Rule.FLOOR, Math::floorDiv);
    check(Rule.TRUNCATE, (a, b) -> a / b);
    check(Rule.REMAINDER, (a, b) -> a % b);
  }
}
