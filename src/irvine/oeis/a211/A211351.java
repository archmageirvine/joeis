package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.ColexPartitionTriangle;

/**
 * A211351 Refined triangle A091867: T(n,k) is the number of noncrossing partitions of an n-set that are of type k (k-th integer partition, defined by A194602).
 * @author Gregory Morse
 */
public class A211351 extends ColexPartitionTriangle {

  /** Construct the sequence. */
  public A211351() {
    super(1, 1, false);
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    return Functions.FACTORIAL.z(n).multiply(IntegerPartition.multiplicity(p))
      .divide(Functions.FACTORIAL.z(p.length)).divide(Functions.FACTORIAL.z(n + 1 - p.length));
  }
}
