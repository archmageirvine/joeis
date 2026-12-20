package irvine.oeis.a007;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A007294 Number of partitions of n into nonzero triangular numbers.
 * @author Sean A. Irvine
 */
public class A007294 extends Sequence0 implements DirectSequence {

  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    if (index >= mCounts.length) {
      final int size = Math.max(Math.addExact(index, 1), 2 * mCounts.length);
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      mCounts[0] = Z.ONE;
      // Include each positive triangular part with unrestricted multiplicity.
      for (long k = 1, part = 1; part < size; part += ++k) {
        for (int j = (int) part; j < size; ++j) {
          mCounts[j] = mCounts[j].add(mCounts[j - (int) part]);
        }
      }
    }
    return mCounts[index];
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
