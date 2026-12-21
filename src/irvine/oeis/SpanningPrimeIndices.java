package irvine.oeis;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

import irvine.oeis.a320.A320456;

/**
 * Heinz numbers whose parts, decoded again as partitions, span an initial interval.
 * @author Gregory Morse
 */
public class SpanningPrimeIndices extends FilterSequence {

  /**
   * Construct the sequence.
   * @param empty include the empty partition
   * @param accept condition on the prime indices
   * @param regular require equal block lengths and equal vertex multiplicities
   */
  protected SpanningPrimeIndices(final boolean empty, final Predicate<int[]> accept, final boolean regular) {
    super(1, empty ? new A320456() : new A320456().skip(1), n -> {
      final int[] p = HeinzPartitionSequence.partition(n.longValueExact());
      return accept.test(p) && (!regular || isRegular(p));
    });
  }

  /** Check that the prime indices are distinct. */
  protected static boolean distinct(final int[] p) {
    return HeinzPartitionSequence.distinct(p);
  }

  private static boolean isRegular(final int[] p) {
    final Map<Integer, Integer> counts = new HashMap<>();
    int size = -1;
    for (final int part : p) {
      final int[] block = HeinzPartitionSequence.partition(part);
      if (size >= 0 && size != block.length) {
        return false;
      }
      size = block.length;
      for (final int v : block) {
        counts.merge(v, 1, Integer::sum);
      }
    }
    return counts.values().stream().distinct().count() <= 1;
  }
}
