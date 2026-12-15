package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;

/**
 * Count integer partitions subject to a predicate on the parts and their multiplicities.
 * @author Gregory Morse
 */
public class PartitionPredicateSequence extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param offset initial index
   * @param empty whether the empty partition qualifies at zero
   * @param predicate test on a nonempty partition in decreasing order
   */
  protected PartitionPredicateSequence(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, n -> n == 0 ? (empty ? Z.ONE : Z.ZERO) : IntegerPartition.count(Math.toIntExact(n), predicate));
  }

  /** Smallest or largest multiplicity among parts present. */
  protected static int multiplicity(final int[] p, final boolean largest) {
    int result = largest ? 0 : p.length;
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      result = largest ? Math.max(result, i - start) : Math.min(result, i - start);
    }
    return result;
  }

  /** Compare the sum of singleton parts with the sum of repeated parts. */
  protected static int balance(final int[] p) {
    int difference = 0;
    for (int j = 0; j < p.length; ++j) {
      final boolean repeated = (j > 0 && p[j] == p[j - 1]) || (j + 1 < p.length && p[j] == p[j + 1]);
      difference += repeated ? -p[j] : p[j];
    }
    return difference;
  }

  /** Whether the multiplicity of the specified part is itself a part. */
  protected static boolean hasMultiplicity(final int[] p, final long part) {
    return part > 0 && part <= p[0] && PartitionUtils.isPart(p, PartitionUtils.count(p, (int) part));
  }

  /** Alternating occurrences of h and other parts, with the specified number of h endpoints. */
  protected static boolean separates(final int[] p, final long h, final int ends) {
    return p.length >= 2 && h > 0 && h <= p[0] && 2L * PartitionUtils.count(p, (int) h) == p.length + (long) ends - 1;
  }
}
