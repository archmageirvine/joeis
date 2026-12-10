package irvine.oeis.a087;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087716 Base-2 pseudoprimes (see A001567) of the form j*p(i)# - p(k) or j*p(i)# + p(k), p(i) and p(k) primes with p(i) &lt; p(k) &lt; p(i+1)^2 and 0 &lt; j &lt; p(i+1).
 * @author Sean A. Irvine
 */
public class A087716 extends Sequence0 {

  private final TreeSet<Z> mA = new TreeSet<>();
  private Z mPrimorial = Z.ONE;
  private long mP = 1;

  private boolean isPseudoprime2(final Z t) {
    return Z.TWO.modPow(t.subtract(1), t).isOne() && !t.isProbablePrime();
  }

  @Override
  public Z next() {
    while (mA.isEmpty()) {
      mP = Functions.NEXT_PRIME.l(mP);
      mPrimorial = mPrimorial.multiply(mP);
      final long q = Functions.NEXT_PRIME.l(mP);
      final long q2 = q * q;
      for (long j = 1; j < q; ++j) {
        final Z pj = mPrimorial.multiply(j);
        for (long pk = q; pk < q2; pk = Functions.NEXT_PRIME.l(pk)) {
          final Z minus = pj.subtract(pk);
          if (minus.signum() > 0 && isPseudoprime2(minus)) {
            mA.add(minus);
          }
          final Z plus = pj.add(pk);
          if (isPseudoprime2(plus)) {
            mA.add(plus);
          }
        }
      }
    }
    return mA.pollFirst();
  }
}
