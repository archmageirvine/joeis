package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.PartitionPairCounts;

/**
 * A318393 Regular tetrangle where T(n,k,i) is the number of pairs of set partitions of {1,...,n} with meet of length k and join of length i.
 * @author Gregory Morse
 */
public class A318393 extends Sequence1 {

  private final PartitionPairCounts mCounts = new PartitionPairCounts();
  private int mN = 1;
  private int mMeet = 1;
  private int mJoin = 0;

  @Override
  public Z next() {
    if (++mJoin > mMeet) {
      mJoin = 1;
      if (++mMeet > mN) {
        ++mN;
        mMeet = 1;
      }
    }
    return mCounts.byMeetJoin(mN, mMeet, mJoin);
  }
}
