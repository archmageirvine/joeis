package irvine.oeis.a088;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002113;

/**
 * A088052 Beginning with 1, palindromes such that successive differences are distinct primes.
 * @author Sean A. Irvine
 */
public class A088052 extends Sequence1 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private final Sequence mPalindromes = new A002113().skip(2);
  private Z mA = null;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.ONE;
      return Z.ONE;
    }
    final Z t = mA;
    while (true) {
      mA = mPalindromes.next();
      final Z diff = mA.subtract(t);
      if (diff.isProbablePrime() && mSeen.add(diff)) {
        return mA;
      }
    }
  }
}
