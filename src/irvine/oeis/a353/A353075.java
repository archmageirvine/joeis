package irvine.oeis.a353;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.HashSet;
import java.util.Set;

/**
 * A353075 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not appeared that shares a factor with a(n-1) * a(n-2) + |a(n-1) - a(n-2)|.
 * @author Gregory Morse
 */
public class A353075 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mPrevious;
  private Z mLast;

  // A small divisor can settle the minimum without factoring the cofactor.
  private Z select(final Z n) {
    Z target = n;
    Z best = null;
    long prime = 2;
    while (!Z.ONE.equals(target)) {
      if (best != null && best.compareTo(prime) <= 0) {
        break;
      }
      final Z p;
      if (target.compareTo(prime * prime) < 0) {
        p = target;
      } else if (prime > 1000000) {
        p = Functions.LPF.z(target);
      } else if (target.mod(prime) == 0) {
        p = Z.valueOf(prime);
      } else {
        prime = mPrime.nextPrime(prime);
        continue;
      }
      Z v = p;
      while (mUsed.contains(v)) {
        v = v.add(p);
      }
      if (best == null || v.compareTo(best) < 0) {
        best = v;
      }
      if (best.equals(p)) {
        break;
      }
      do {
        target = target.divide(p);
      } while (target.mod(p).isZero());
    }
    return best;
  }

  @Override
  public Z next() {
    final Z next = mPrevious == null ? Z.valueOf(mUsed.size() + 1) : select(mLast.multiply(mPrevious).add(mLast.subtract(mPrevious).abs()));
    mPrevious = mLast;
    mLast = next;
    mUsed.add(next);
    return next;
  }
}
