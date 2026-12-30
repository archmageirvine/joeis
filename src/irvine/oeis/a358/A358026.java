package irvine.oeis.a358;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A358026 Let G(n) = gcd(a(n-2),a(n-1)), a(1)=1, a(2)=2, a(3)=3. Thereafter if G(n) = 1, a(n) is the least novel m sharing a divisor with both a(n-2) and a(n-1). If G(n) &gt; 1 and every prime divisor of a(n-1) also divides a(n-2), a(n) is the least m prime to both a(n-1) and a(n-2). Otherwise a(n) is the least novel multiple of any prime divisor of a(n-1) which does not divide a(n-2).
 * @author Gregory Morse
 */
public class A358026 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mOlder = Z.ONE;
  private Z mLast = Z.ONE;
  private Z mLeast = Z.ONE;

  private Z multiple(final Z d) {
    Z t = d;
    while (mUsed.contains(t)) {
      t = t.add(d);
    }
    return t;
  }

  protected Z shareBoth(final Z a, final Z b) {
    Z best = null;
    final Z[] primes = Jaguar.factor(b).toZArray();
    for (final Z p : Jaguar.factor(a).toZArray()) {
      for (final Z q : primes) {
        final Z t = multiple(p.equals(q) ? p : p.multiply(q));
        if (best == null || t.compareTo(best) < 0) {
          best = t;
        }
      }
    }
    return best;
  }

  protected Z coprime(final Z a, final Z b) {
    Z t = mLeast;
    while (mUsed.contains(t) || !t.gcd(a).isOne() || !t.gcd(b).isOne()) {
      t = t.add(1);
    }
    return t;
  }

  protected Z select(final Z a, final Z b) {
    if (a.gcd(b).isOne()) {
      return shareBoth(a, b);
    }
    Z best = null;
    for (final Z p : Jaguar.factor(b).toZArray()) {
      if (!a.mod(p).isZero()) {
        final Z t = multiple(p);
        if (best == null || t.compareTo(best) < 0) {
          best = t;
        }
      }
    }
    return best == null ? coprime(a, b) : best;
  }

  protected Z third() {
    return Z.THREE;
  }

  @Override
  public Z next() {
    final Z t = mUsed.size() < 2 ? mLeast : mUsed.size() == 2 ? third() : select(mOlder, mLast);
    mUsed.add(t);
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mOlder = mLast;
    mLast = t;
    return t;
  }
}
