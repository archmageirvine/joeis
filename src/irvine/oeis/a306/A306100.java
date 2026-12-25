package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A306100 Square array T(n,k) = number of plane partitions of n with parts colored in (at most) k colors; n &gt;= 0, k &gt;= 0; read by antidiagonals.
 * @author Gregory Morse
 */
public class A306100 extends UpperLeftTriangle {
  private final PlanePartitionLayers mCounts = new PlanePartitionLayers();

  /** Construct the sequence. */
  public A306100() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCounts.colored(n, k);
  }
}
