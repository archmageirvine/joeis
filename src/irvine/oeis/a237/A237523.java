package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A237523 a(n) = |{0 &lt; k &lt; n/2: phi(k*(n-k)) + 1 is a square}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A237523 extends Sequence1 {

  private final DynamicLongArray mPhi = new DynamicLongArray();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    mPhi.set(mN, Functions.PHI.l(mN));
    long count = 0;
    for (int k = 1; k < mN - k; ++k) {
      // phi(ab) = phi(a) phi(b) g / phi(g), g = gcd(a,b).
      final int g = Functions.GCD.i(k, mN - k);
      final long v = Math.multiplyExact(mPhi.get(k) / mPhi.get(g), mPhi.get(mN - k));
      if (Predicates.SQUARE.is(Math.addExact(Math.multiplyExact(v, g), 1))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
