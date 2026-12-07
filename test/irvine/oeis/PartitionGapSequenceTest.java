package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.PartitionGapSequence.Gaps;
import junit.framework.TestCase;

/**
 * Independent enumeration of distinct parts to check the gap restrictions.
 * @author Gregory Morse
 */
public class PartitionGapSequenceTest extends TestCase {
  private static boolean allowed(final Gaps rule, final int[] parts, final int size) {
    int prev = 0;
    for (int j = 1; j < size; ++j) {
      final int gap = parts[j] - parts[j - 1];
      switch (rule) {
        case ODD:
          if ((gap & 1) == 0) {
            return false;
          }
          break;
        case EVEN:
          if ((gap & 1) == 1) {
            return false;
          }
          break;
        case INCREASING:
          if (gap < prev) {
            return false;
          }
          break;
        case STRICTLY_INCREASING:
        case INCREASING_ABOVE_FIRST:
          if (gap <= prev || j == 1 && rule == Gaps.INCREASING_ABOVE_FIRST && gap <= parts[0]) {
            return false;
          }
          break;
        case DECREASING:
        case DECREASING_AT_MOST_FIRST:
          if (j > 1 && gap > prev || j == 1 && rule == Gaps.DECREASING_AT_MOST_FIRST && gap > parts[0]) {
            return false;
          }
          break;
        default:
          if (j > 1 && gap >= prev || j == 1 && rule == Gaps.DECREASING_BELOW_FIRST && gap >= parts[0]) {
            return false;
          }
          break;
      }
      prev = gap;
    }
    return true;
  }

  private static long literal(final Gaps rule, final int n, final int min, final int[] parts, final int len) {
    if (n == 0) {
      return allowed(rule, parts, len) ? 1 : 0;
    }
    long count = 0;
    for (int start = min; start <= n; ++start) {
      parts[len] = start;
      count += literal(rule, n - start, start + 1, parts, len + 1);
    }
    return count;
  }

  public void testAllGaps() {
    for (final Gaps rule : Gaps.values()) {
      final Sequence seq = new PartitionGapSequence(rule);
      for (int n = 0; n <= 23; ++n) {
        assertEquals(Z.valueOf(literal(rule, n, 1, new int[n], 0)), seq.next());
      }
    }
  }
}
