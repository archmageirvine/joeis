package irvine.oeis.a091;

import irvine.math.partition.PlanePartitionLayers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A091298 Triangle read by rows: T(n,k) is the number of plane partitions of n containing exactly k parts.
 * @author Gregory Morse
 */
public class A091298 extends BaseTriangle {
  private final PlanePartitionLayers mCounts = new PlanePartitionLayers();

  /** Construct the sequence. */
  public A091298() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.count(n, k);
  }
}
