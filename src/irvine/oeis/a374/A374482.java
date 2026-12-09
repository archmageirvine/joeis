package irvine.oeis.a374;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.a347.A347381;

/**
 * A374482 Indices of records in A347381, where A347381 is the distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940).
 * and sigma(n) in the Doudna-tree (A005940).
 * @author Gregory Morse
 */
public class A374482 extends Sequence1 {

  /** Construct the sequence. */
  public A374482() {
    super();
  }

  private final Fast mPrime = new Fast();
  private final A347381 mDistance = new A347381();
  private long mN = 0;
  private long mNextPrime = 2;
  private int mRecord = -1;

  @Override
  public Z next() {
    while (true) {
      if (mNextPrime > mN + 1 && mNextPrime > 4 && DoudnaTree.compositeDepthBound(mNextPrime - 1) <= mRecord) {
        // All skipped composite labels have distance at most the record.
        mN = mNextPrime;
      } else {
        ++mN;
      }
      if (mN == mNextPrime) {
        mNextPrime = mPrime.nextPrime(mN);
      }
      final int distance = mDistance.a(mN).intValueExact();
      if (distance > mRecord) {
        mRecord = distance;
        return Z.valueOf(mN);
      }
    }
  }
}
