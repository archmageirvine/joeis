package irvine.oeis.a088;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002113;

/**
 * A088053 Primes arising as the successive difference of terms of A088052. a(n) = A088052(n+1)-A088052(n).
 * @author Sean A. Irvine
 */
public class A088053 extends Sequence1 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private final Sequence mPalindromes = new A002113().skip(2);
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z t = mA;
    while (true) {
      mA = mPalindromes.next();
      final Z diff = mA.subtract(t);
      if (diff.isProbablePrime() && mSeen.add(diff)) {
        return diff;
      }
    }
  }
}
