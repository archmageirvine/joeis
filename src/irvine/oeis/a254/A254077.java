package irvine.oeis.a254;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * A254077 a(n) = n if n &lt;= 3, otherwise the smallest number not occurring earlier such that gcd(a(n),a(n-2)) &gt; gcd(a(n),a(n-1)).
 * @author Gregory Morse
 */
public class A254077 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final DynamicIntArray mFirst = new DynamicIntArray();
  private int mOlder = 0;
  private int mLast = 0;

  // A qualifying k must have more copies of some prime p in common
  // with mOlder than with mLast. Search multiples of p^(1+v_p(mLast)).
  private long candidate(final int p, final long best) {
    int step = p;
    for (int t = mLast; t % p == 0; t /= p) {
      step *= p;
    }
    long k = Math.max(step, mFirst.get(step));
    while (k < best && mUsed.get((int) k)) {
      k += step;
    }
    if (k < best) {
      mFirst.set(step, (int) k);
      for (; k < best; k += step) {
        if (!mUsed.get((int) k) && Functions.GCD.i((int) k, mOlder) > Functions.GCD.i((int) k, mLast)) {
          return k;
        }
      }
    }
    return best;
  }

  @Override
  public Z next() {
    long best = (long) Integer.MAX_VALUE + 1;
    if (mLast < 3) {
      best = mLast + 1;
    } else {
      int x = mOlder / Functions.GCD.i(mOlder, mLast);
      if (x == 1) {
        return null;
      }
      for (int p = 2; p <= x / p; p += p == 2 ? 1 : 2) {
        if (x % p == 0) {
          best = candidate(p, best);
          do {
            x /= p;
          } while (x % p == 0);
        }
      }
      if (x > 1) {
        best = candidate(x, best);
      }
    }
    mOlder = mLast;
    mLast = Math.toIntExact(best);
    mUsed.set(mLast);
    return Z.valueOf(mLast);
  }
}
