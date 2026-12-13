package irvine.oeis.a121;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A121711 Lexicographically earliest permutation of the natural numbers such that gcd(s(k-1)+1, a(k)) greater than gcd(s(k-1), a(k)+1), where s is the sum of preceding terms (A121712); a(1)=1.
 * @author Gregory Morse
 */
public class A121711 extends Sequence1 {

  private final HashSet<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    Z t = mLeast;
    if (!mSum.isZero()) {
      final Z after = mSum.add(1);
      while (mUsed.contains(t) || after.gcd(t).compareTo(mSum.gcd(t.add(1))) <= 0) {
        t = t.add(1);
      }
    }
    mUsed.add(t);
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mSum = mSum.add(t);
    return t;
  }
}
