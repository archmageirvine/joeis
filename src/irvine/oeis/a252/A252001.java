package irvine.oeis.a252;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A252001 Lexicographically earliest permutation of the positive integers, such that a carry occurs when adjacent terms are added in decimal representation.
 * @author Gregory Morse
 */
public class A252001 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.TWO;
  private Z mPrevious;

  private static boolean carry(final String u, final String v) {
    for (int i = u.length() - 1, j = v.length() - 1; i >= 0 && j >= 0; --i, --j) {
      if (u.charAt(i) + v.charAt(j) >= 2 * '0' + 10) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (mPrevious == null) {
      mPrevious = Z.ONE;
      return mPrevious;
    }
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    final String p = mPrevious.toString();
    for (Z k = mLeast; ; k = k.add(1)) {
      if (!mUsed.contains(k) && carry(p, k.toString())) {
        mUsed.add(k);
        mPrevious = k;
        return k;
      }
    }
  }
}
