package irvine.oeis.a356;

import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LeastDivisibleProductSequence;

/**
 * A356164 a(n) is the smallest positive k such that n divides k*A003961(k), where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A356164 extends LeastDivisibleProductSequence {

  private final Fast mPrime = new Fast();

  @Override
  protected void addExponents(final long k, final FactorSequence fs, final Z[] factors, final Map<Z, Integer> powers) {
    for (final Z p : factors) {
      powers.merge(mPrime.nextPrime(p), fs.getExponent(p), Integer::sum);
    }
  }
}
