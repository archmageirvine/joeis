package irvine.oeis.a337;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337246 Sum of the first coordinates of all pairs of prime divisors of n, (p,q), such that p &lt;= q.
 * @author Gregory Morse
 */
public class A337246 extends LambdaSequence {

  /** Construct the sequence. */
  public A337246() {
    super(1, n -> {
      final Z[] primes = Jaguar.factor(n).toZArray();
      Z sum = Z.ZERO;
      for (int k = 0; k < primes.length; ++k) {
        sum = sum.add(primes[k].multiply(primes.length - k));
      }
      return sum;
    });
  }
}
