package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.PartitionGapSequence.Order;
import junit.framework.TestCase;

/**
 * Check weighted gap counting against enumeration of the partitions themselves.
 * @author Gregory Morse
 */
public class PartitionGapSequenceGeneralTest extends TestCase {

  private static boolean accepts(final int[] p, final Order order, final boolean terminal) {
    for (int i = 1; i < p.length - (terminal ? 0 : 1); ++i) {
      final int first = p[i - 1] - p[i];
      final int second = i + 1 < p.length ? p[i] - p[i + 1] : p[i] - (order == Order.NONINCREASING ? 1 : 0);
      switch (order) {
        case UNEQUAL:
          if (first == second) {
            return false;
          }
          break;
        case NONDECREASING:
          if (first > second) {
            return false;
          }
          break;
        case INCREASING:
          if (first >= second) {
            return false;
          }
          break;
        case NONINCREASING:
          if (first < second) {
            return false;
          }
          break;
        default:
          if (first <= second) {
            return false;
          }
          break;
      }
    }
    return true;
  }

  private static void check(final Order order, final boolean terminal) {
    final PartitionGapSequence seq = new PartitionGapSequence(order, terminal);
    for (int n = 0; n <= 34; ++n) {
      final IntegerPartition partitions = new IntegerPartition(n);
      long count = 0;
      int[] p;
      while ((p = partitions.next()) != null) {
        if (accepts(p, order, terminal)) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }

  public void testInternalGaps() {
    for (final Order order : Order.values()) {
      check(order, false);
    }
  }

  public void testFinalGap() {
    check(Order.NONDECREASING, true);
    check(Order.INCREASING, true);
    check(Order.NONINCREASING, true);
  }
}
