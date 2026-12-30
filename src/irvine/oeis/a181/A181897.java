package irvine.oeis.a181;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.ColexPartitionTriangle;

/**
 * A181897 Triangle of refined rencontres numbers: T(n,k) is the number of permutations of n elements with cycle type k (k-th integer partition, defined by A194602).
 * @author Gregory Morse
 */
public class A181897 extends ColexPartitionTriangle {

  /** Construct the sequence. */
  public A181897() {
    super(1, 1, false);
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    return IntegerPartition.permCount(p);
  }
}
