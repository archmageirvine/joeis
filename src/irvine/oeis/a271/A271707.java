package irvine.oeis.a271;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A271707 Triangle read by rows, T(n,k) = Sum_{p in P(n,k)} Aut(p) where P(n,k) are the partitions of n with length k and Aut(p) = 1^j[1]*j[1]!*...*n^j[n]*j[n]! where j[m] is the number of parts in the partition p equal to m; for n&gt;=0 and 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A271707 extends Triangle {

  private final boolean mLength;
  private Z[] mCounts;

  /**
   * Construct the sequence.
   * @param length group by length rather than largest part
   */
  protected A271707(final boolean length) {
    hasRAM(false);
    mLength = length;
  }

  /** Construct the sequence. */
  public A271707() {
    this(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      mCounts = new Z[n + 1];
      Arrays.fill(mCounts, Z.ZERO);
      final IntegerPartition ip = new IntegerPartition(n);
      int[] p;
      while ((p = ip.next()) != null) {
        final int index = mLength ? p.length : p[0];
        mCounts[index] = mCounts[index].add(IntegerPartition.aut(p));
      }
    }
    return mCounts[k];
  }
}
