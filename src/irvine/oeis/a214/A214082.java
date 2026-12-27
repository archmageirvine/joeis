package irvine.oeis.a214;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A214082 Size of conjugacy classes of GL(4,2) arranged by order of elements in that class.
 * @author Georg Fischer, Gregory Morse
 */
public class A214082 extends FiniteSequence {

  /** Construct the sequence. */
  public A214082() {
    super(1, FINITE, new Z[0]);
    // GL(4,2) is isomorphic to A8. A cycle type splits into two
    // equal-sized classes precisely when the lengths are odd and distinct.
    final IntegerPartition partitions = new IntegerPartition(8);
    final TreeMap<Integer, List<Z>> classes = new TreeMap<>();
    int[] p;
    while ((p = partitions.next()) != null) {
      if ((p.length & 1) == 0) {
        final int[] counts = new int[9];
        IntegerPartition.toCountForm(p, counts);
        boolean split = true;
        for (final int k : p) {
          if ((k & 1) == 0 || counts[k] > 1) {
            split = false;
            break;
          }
        }
        final List<Z> sizes = classes.computeIfAbsent(IntegerPartition.ord(counts), k -> new ArrayList<>());
        final Z size = IntegerPartition.permCount(p);
        if (split) {
          sizes.add(size.divide2());
          sizes.add(size.divide2());
        } else {
          sizes.add(size);
        }
      }
    }
    for (final List<Z> sizes : classes.values()) {
      Collections.sort(sizes);
      sizes.forEach(this::add);
    }
  }
}
