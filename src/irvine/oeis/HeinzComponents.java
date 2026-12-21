package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.partition.PartitionConnectivity;
import irvine.math.z.Z;

/**
 * Connected components of partitions encoded by Heinz numbers.
 * @author Gregory Morse
 */
public final class HeinzComponents {

  private HeinzComponents() { }

  /**
   * Return the sorted least common multiples of the components.
   * @param n Heinz number
   * @param shift increment applied to each part
   * @return one entry per component, retaining isolated ones
   */
  public static List<Z> components(final long n, final int shift) {
    final List<Z> res = new ArrayList<>();
    for (final int part : HeinzPartitionSequence.partition(n)) {
      Z m = Z.valueOf(part).add(shift);
      // The existing components have pairwise coprime least common multiples.
      final Iterator<Z> it = res.iterator();
      while (it.hasNext()) {
        final Z v = it.next();
        if (!m.gcd(v).isOne()) {
          m = m.lcm(v);
          it.remove();
        }
      }
      res.add(m);
    }
    Collections.sort(res);
    return res;
  }

  /** Test for a single nonempty component. */
  public static boolean connected(final Z n) {
    return PartitionConnectivity.connected(HeinzPartitionSequence.partition(n.longValueExact()));
  }
}
