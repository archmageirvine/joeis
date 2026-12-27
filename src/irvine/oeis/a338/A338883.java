package irvine.oeis.a338;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A338883 Orders of elements of the Rubik's Cube group.
 * @author Georg Fischer, Gregory Morse
 */
public class A338883 extends FiniteSequence {

  private static Set<Integer> orders(final int pieces, final int orientations, final int parity) {
    final Set<Integer> orders = new HashSet<>();
    final IntegerPartition partitions = new IntegerPartition(pieces);
    int[] cycles;
    while ((cycles = partitions.next()) != null) {
      if (((pieces - cycles.length) & 1) == parity) {
        int order = 1;
        for (final int length : cycles) {
          order = Functions.LCM.i(order, length);
        }
        orders.add(order);
        // Twist a cycle having maximal 2- or 3-adic valuation and compensate in a second cycle.
        if (cycles.length > 1) {
          orders.add(orientations * order);
        }
      }
    }
    return orders;
  }

  /** Construct the sequence. */
  public A338883() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> orders = new TreeSet<>();
    // Corner and edge permutations must have the same parity.
    for (int parity = 0; parity < 2; ++parity) {
      final Set<Integer> edges = orders(12, 2, parity);
      for (final int c : orders(8, 3, parity)) {
        for (final int e : edges) {
          orders.add(Functions.LCM.z(c, e));
        }
      }
    }
    orders.forEach(this::add);
  }
}
