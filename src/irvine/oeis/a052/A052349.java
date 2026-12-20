package irvine.oeis.a052;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A052349 Lexicographically earliest sequence of distinct positive integers such that no subsequence sums to a prime.
 * @author Sean A. Irvine
 */
public class A052349 extends Sequence1 {

  private final List<Z> mSums = new ArrayList<>(List.of(Z.ZERO));
  private Z mLast;

  protected Z successor(final Z n) {
    return n.add(1);
  }

  private boolean isOk(final Z n) {
    for (final Z s : mSums) {
      final Z t = n.add(s);
      if ((t.isOdd() || Z.TWO.equals(t)) && t.isProbablePrime()) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    Z n = mLast == null ? Z.ONE : successor(mLast);
    while (!isOk(n)) {
      n = successor(n);
    }
    // Only the subsets containing the new term give new sums.
    for (int k = mSums.size() - 1; k >= 0; --k) {
      mSums.add(n.add(mSums.get(k)));
    }
    mLast = n;
    return n;
  }
}
