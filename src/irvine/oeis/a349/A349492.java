package irvine.oeis.a349;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A349492 a(1)=1, a(2)=6; for n &gt; 2, a(n) is the smallest unused positive number such that gcd(a(n-1)+n, a(n)) &gt; 1, gcd(a(n-1), a(n)) &gt; 1, and gcd(n, a(n)) &gt; 1.
 * @author Gregory Morse
 */
public class A349492 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLast = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN <= 2) {
      mLast = mN == 1 ? Z.ONE : Z.SIX;
    } else {
      final Z[] primes = Jaguar.factor(mLast).toZArray();
      final Z[] sum = Jaguar.factor(mLast.add(mN)).toZArray();
      Z best = null;
      for (final Z p : Jaguar.factor(mN).toZArray()) {
        for (final Z q : primes) {
          for (final Z r : sum) {
            final Z d = p.lcm(q).lcm(r);
            Z t = d;
            while (mUsed.contains(t)) {
              t = t.add(d);
            }
            if (best == null || t.compareTo(best) < 0) {
              best = t;
            }
          }
        }
      }
      mLast = best;
    }
    mUsed.add(mLast);
    return mLast;
  }
}
