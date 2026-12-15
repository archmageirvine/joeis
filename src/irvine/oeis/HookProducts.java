package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Hook products of partitions in nondecreasing order.
 * @author Gregory Morse
 */
public class HookProducts extends FiniteSequence {

  private static List<Z> products(final int n) {
    final List<Z> res = new ArrayList<>();
    final IntegerPartition part = new IntegerPartition(n);
    final Z f = Functions.FACTORIAL.z(n);
    int[] p;
    while ((p = part.next()) != null) {
      res.add(f.divide(IntegerPartition.numStandardYoungTableaux(p)));
    }
    Collections.sort(res);
    return res;
  }

  /**
   * Construct the sequence.
   * @param n number being partitioned
   */
  public HookProducts(final int n) {
    super(1, FINITE, products(n));
  }
}
