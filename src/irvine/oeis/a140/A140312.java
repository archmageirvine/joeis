package irvine.oeis.a140;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A140312 Number of distinct values of Product_{p is in P} (m(p,P)+1) where m(p,P) is the multiplicity of part p in partition P, when P ranges over all partitions of n.
 * @author Gregory Morse
 */
public class A140312 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Set<Z> values = new HashSet<>();
    final IntegerPartition ip = new IntegerPartition(++mN);
    int[] p;
    while ((p = ip.next()) != null) {
      Z product = Z.ONE;
      for (final int part : p) {
        product = product.multiply(PartitionUtils.count(p, part) + 1);
      }
      values.add(product);
    }
    return Z.valueOf(values.size());
  }
}
