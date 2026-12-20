package irvine.oeis.a062;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062065 a(1) = 1; for n &gt;= 1, a(n+1) is smallest number such that the sums of any one, two or three of a(1), ..., a(n) are distinct (repetitions not allowed).
 * @author Sean A. Irvine
 */
public class A062065 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final ArrayList<Z> mPairs = new ArrayList<>();
  private final HashSet<Z> mSums = new HashSet<>();
  private Z mN = Z.ZERO;

  private boolean conflicts(final ArrayList<Z> sums) {
    for (final Z s : sums) {
      if (mSums.contains(mN.add(s))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (mSums.contains(mN) || conflicts(mTerms) || conflicts(mPairs));
    for (final Z pair : mPairs) {
      mSums.add(mN.add(pair));
    }
    for (final Z t : mTerms) {
      final Z pair = mN.add(t);
      mPairs.add(pair);
      mSums.add(pair);
    }
    mTerms.add(mN);
    mSums.add(mN);
    return mN;
  }
}
