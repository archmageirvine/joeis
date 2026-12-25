package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A306101 Square array T(n,k) = number of plane partitions of n with parts colored in (at most) k colors; n, k &gt;= 1; read by antidiagonals.
 * @author Gregory Morse
 */
public class A306101 extends UpperLeftTriangle {
  private final PlanePartitionLayers mCounts = new PlanePartitionLayers();

  /** Construct the sequence. */
  public A306101() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCounts.colored(n, k);
  }
}
