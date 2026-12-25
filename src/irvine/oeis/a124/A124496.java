package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.recur.LastBlockSize;
import irvine.oeis.triangle.Triangle;

/**
 * A124496 Triangle read by rows: T(n,k) is the number of set partitions of {1,2,...,n} in which the size of the last block is k, 1&lt;=k&lt;=n; the blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A124496 extends Triangle {

  /** Construct the sequence. */
  public A124496() {
    super(1);
  }

  private final LastBlockSize mCounts = new LastBlockSize();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.count(n + 1, k + 1);
  }
}
