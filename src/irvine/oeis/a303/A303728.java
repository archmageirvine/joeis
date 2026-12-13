package irvine.oeis.a303;

import java.util.TreeMap;

import irvine.math.group.PermutationCycleSubgroups;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A303728 Triangle read by rows: T(n,k) is the number of labeled cyclic subgroups of order k in the alternating group A_n, 1 &lt;= k &lt;= A051593(n).
 * @author Gregory Morse
 */
public class A303728 extends Sequence1 {

  private int mN = 0;
  private Z mK = Z.ONE;
  private Z mLast = Z.ZERO;
  private TreeMap<Z, Z> mCounts;

  @Override
  public Z next() {
    if (mK.compareTo(mLast) > 0) {
      mCounts = PermutationCycleSubgroups.counts(++mN, true, false, false);
      mLast = mCounts.lastKey();
      mK = Z.ONE;
    }
    final Z result = mCounts.getOrDefault(mK, Z.ZERO);
    mK = mK.add(1);
    return result;
  }
}
