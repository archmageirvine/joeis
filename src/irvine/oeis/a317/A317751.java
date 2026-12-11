package irvine.oeis.a317;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317751 Number of divisors d of n such that there exists a factorization of n into factors &gt; 1 with GCD d.
 * @author Gregory Morse
 */
public class A317751 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    // Apart from n itself (the singleton), d > 1 is attained iff d^2 divides n:
    // the two factors d and n/d then suffice. GCD 1 needs two distinct primes.
    final FactorSequence fs = Jaguar.factor(mN);
    Z count = Z.ONE;
    for (final Z p : fs.toZArray()) {
      count = count.multiply((fs.getExponent(p) / 2) + 1L);
    }
    return count.add(fs.omega() > 1 ? 1 : 0);
  }
}
