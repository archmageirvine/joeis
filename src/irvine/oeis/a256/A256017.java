package irvine.oeis.a256;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A256017 Least integer k &gt; n such that all divisors of n are exactly the first divisors of k in increasing order.
 * @author Gregory Morse
 */
public class A256017 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final FactorSequence fs = Jaguar.factor(n);
    // Multiplication by p introduces p^(v_p(n)+1) as the least new divisor.
    Z best = mPrime.nextPrime(n);
    for (final Z p : fs.toZArray()) {
      if (p.pow(fs.getExponent(p) + 1).compareTo(n) > 0) {
        best = p;
        break;
      }
    }
    return n.multiply(best);
  }
}
