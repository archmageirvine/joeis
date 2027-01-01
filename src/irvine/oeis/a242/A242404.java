package irvine.oeis.a242;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242404 a(n) = Sum over i and j with j&lt;=i and i=1.. sopf(n) of binomial(d(i), d(j)), where d(i) are the prime divisors of n and sopf(n) = sum of the distinct primes dividing n (A008472).
 * @author Gregory Morse
 */
public class A242404 extends LambdaSequence {

  /** Construct the sequence. */
  public A242404() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).toZArray();
      Z sum = Z.ZERO;
      for (int i = 0; i < d.length; ++i) {
        for (int j = 0; j <= i; ++j) {
          sum = sum.add(Binomial.binomial(d[i], d[j]));
        }
      }
      return sum;
    });
  }
}
