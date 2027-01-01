package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A358207 Numbers k such that k^2 + 2 is a palindrome.
 * @author Gregory Morse
 */
public class A358207 extends Sequence1 {

  private long mK = -1;
  private long mScale = 1;

  @Override
  public Z next() {
    while (++mK <= 3037000499L) {
      final long t = mK * mK + 2;
      if (t / mScale >= 10) {
        mScale *= 10;
      }
      if (t % 10 == t / mScale && Predicates.PALINDROME.is(t)) {
        return Z.valueOf(mK);
      }
    }
    while (!Predicates.PALINDROME.is(Z.valueOf(mK).square().add(2))) {
      ++mK;
    }
    return Z.valueOf(mK);
  }
}
