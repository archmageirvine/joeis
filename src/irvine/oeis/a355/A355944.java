package irvine.oeis.a355;

import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LeastDivisibleProductSequence;

/**
 * A355944 a(n) = smallest positive k such that n divides k*A276086(k), where A276086 is primorial base exp-function.
 * @author Gregory Morse
 */
public class A355944 extends LeastDivisibleProductSequence {

  private final Fast mPrime = new Fast();

  @Override
  protected void addExponents(final long k, final FactorSequence fs, final Z[] factors, final Map<Z, Integer> powers) {
    long q = k;
    for (long p = 2; q != 0; p = mPrime.nextPrime(p)) {
      final int e = (int) (q % p);
      if (e != 0) {
        powers.merge(Z.valueOf(p), e, Integer::sum);
      }
      q /= p;
    }
  }
}
