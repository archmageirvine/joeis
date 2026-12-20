package irvine.oeis.a033;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A033623 Grundy function for turn-at-most-4-coins game.
 * @author Sean A. Irvine
 */
public class A033623 extends Sequence1 {

  private final HashSet<Z> mTerms = new HashSet<>();
  private final HashSet<Z> mPairs = new HashSet<>();
  private Z mN = Z.ZERO;

  private boolean forbidden(final Z n) {
    if (mPairs.contains(n)) {
      return true;
    }
    // A repeated term in a triple would reduce to a single earlier value.
    for (final Z t : mTerms) {
      if (mPairs.contains(t.xor(n))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (forbidden(mN));
    for (final Z t : mTerms) {
      mPairs.add(t.xor(mN));
    }
    mTerms.add(mN);
    return mN;
  }
}
