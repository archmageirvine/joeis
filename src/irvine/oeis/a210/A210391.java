package irvine.oeis.a210;

import irvine.math.partition.BoundedTableauCounts;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A210391 Number A(n,k) of semistandard Young tableaux over all partitions of n with maximal element &lt;= k; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A210391 extends UpperLeftTriangle {
  private final BoundedTableauCounts mCounts = new BoundedTableauCounts();

  /** Construct the sequence. */
  public A210391() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mCounts.get(n, k);
  }
}
