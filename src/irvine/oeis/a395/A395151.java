package irvine.oeis.a395;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A395151 Number of compositions covered by the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A395151 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A395151() {
    super(0, 0, A395151::covered);
  }

  private static Z covered(final int[] parts) {
    final List<Map<Z, Z>> cache = new ArrayList<>();
    for (int j = 0; j < parts.length; ++j) {
      cache.add(new HashMap<>());
    }
    return count(parts, 0, Z.ONE.shiftLeft(parts.length).subtract(1), cache);
  }

  private static Z count(final int[] parts, final int depth, final Z starts, final List<Map<Z, Z>> cache) {
    if (depth == parts.length || starts.isZero()) {
      return Z.ONE;
    }
    final Map<Z, Z> level = cache.get(depth);
    final Z known = level.get(starts);
    if (known != null) {
      return known;
    }
    // All next parts between consecutive thresholds leave the same set of windows.
    final Map<Integer, Z> drop = new TreeMap<>();
    Z active = Z.ZERO;
    for (int start = 0; start < parts.length - depth; ++start) {
      if (starts.testBit(start)) {
        final Z bit = Z.ONE.shiftLeft(start);
        drop.merge(parts[start + depth], bit, Z::or);
        active = active.or(bit);
      }
    }
    Z total = Z.ONE; // The current prefix is itself a covered composition.
    int previous = 0;
    for (final Map.Entry<Integer, Z> limit : drop.entrySet()) {
      final int bound = limit.getKey();
      total = total.add(count(parts, depth + 1, active, cache).multiply(bound - previous));
      active = active.xor(limit.getValue());
      previous = bound;
    }
    level.put(starts, total);
    return total;
  }
}
