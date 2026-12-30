package irvine.oeis.a355;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A355212 A variant of the EKG sequence (A064413) where the least value not yet in the sequence appears as soon as possible.
 * @author Gregory Morse
 */
public class A355212 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mLast;

  @Override
  public Z next() {
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    if (mLast == null || mLast.isOne() || !mLast.gcd(mLeast).isOne()) {
      mLast = mLeast;
    } else {
      // A bridge between coprime endpoints must contain a prime from each.
      Z best = null;
      final Z[] primes = Jaguar.factor(mLeast).toZArray();
      for (final Z p : Jaguar.factor(mLast).toZArray()) {
        for (final Z q : primes) {
          final Z step = p.multiply(q);
          Z t = step;
          while (mUsed.contains(t)) {
            t = t.add(step);
          }
          if (best == null || t.compareTo(best) < 0) {
            best = t;
          }
        }
      }
      mLast = best;
    }
    mUsed.add(mLast);
    return mLast;
  }
}
