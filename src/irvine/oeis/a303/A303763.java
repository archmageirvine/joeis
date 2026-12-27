package irvine.oeis.a303;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A303763 Permutation of nonnegative integers: a(0) = 0 and for n &gt; 0, a(n) = the least k for which bitor(k,a(n-1)) = a(n-1) and k is not already present, and otherwise, if no such k exists, the least number not already present that can be obtained by cumulatively filling the successive vacant bits of a(n-1) from its least significant end (by toggling 0's to 1's, possibly also one or more leading zeros).
 * @author Gregory Morse
 */
public class A303763 extends Sequence0 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLast = Z.ZERO;
  private Z mMex = Z.ZERO;

  @Override
  public Z next() {
    Z k = Z.ZERO;
    if (mMex.and(mLast).equals(mMex)) {
      k = mMex;
    } else {
      // Visit submasks in increasing order.
      while (k.compareTo(mLast) < 0 && mUsed.contains(k)) {
        k = k.subtract(mLast).and(mLast);
      }
      while (mUsed.contains(k)) {
        k = k.or(k.add(1));
      }
    }
    mUsed.add(k);
    while (mUsed.contains(mMex)) {
      mMex = mMex.add(1);
    }
    mLast = k;
    return k;
  }
}
