package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.MultisetPartitions;
import irvine.oeis.triangle.ColexPartitionTriangle;

/**
 * A249620 Triangle read by rows: T(m,n) = number of partitions of the multiset with m elements and signature corresponding to n-th integer partition (A194602).
 * @author Gregory Morse
 */
public class A249620 extends ColexPartitionTriangle {

  /** Construct the sequence. */
  public A249620() {
    super(0, 0, false);
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    return MultisetPartitions.unrestricted(p);
  }
}
