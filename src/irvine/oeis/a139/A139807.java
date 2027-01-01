package irvine.oeis.a139;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A139807 Number of distinct values of Product_{p is a part of P} (p-1) when P ranges over all partitions of n.
 * @author Gregory Morse
 */
public class A139807 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Set<Z> values = new HashSet<>();
    final IntegerPartition ip = new IntegerPartition(++mN);
    int[] p;
    while ((p = ip.next()) != null) {
      Z product = Z.ONE;
      for (final int part : p) {
        product = product.multiply(part - 1);
      }
      values.add(product);
    }
    return Z.valueOf(values.size());
  }
}
