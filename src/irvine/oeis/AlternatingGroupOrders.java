package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Distribution of element orders by cycle type in an alternating group.
 * @author Gregory Morse
 */
public final class AlternatingGroupOrders {

  private AlternatingGroupOrders() { }

  /**
   * Count elements of each order starting at order one.
   * @param n degree of the group
   * @return counts through the largest order present
   */
  public static List<Z> count(final int n) {
    final List<Z> counts = new ArrayList<>();
    final IntegerPartition parts = new IntegerPartition(n);
    int[] p;
    while ((p = parts.next()) != null) {
      if (((n - p.length) & 1) == 0) {
        int order = 1;
        for (final int cycle : p) {
          order = Functions.LCM.i(order, cycle);
        }
        while (counts.size() < order) {
          counts.add(Z.ZERO);
        }
        counts.set(order - 1, counts.get(order - 1).add(IntegerPartition.permCount(p)));
      }
    }
    return counts;
  }
}
