package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.SquarePartitionCounts;
import irvine.oeis.triangle.Triangle;

/**
 * A096771 Triangle read by rows: T(n,m) is the number of partitions of n that (just) fit inside an m X m box, but not in an (m-1) X (m-1) box. Partitions of n with Max(max part, length) = m.
 * @author Gregory Morse
 */
public class A096771 extends Triangle {

  private final SquarePartitionCounts mCounts = new SquarePartitionCounts();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.count(n + 1, k + 1);
  }

  /** Construct the sequence. */
  public A096771() {
    super(1);
  }
}
