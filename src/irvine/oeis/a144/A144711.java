package irvine.oeis.a144;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A144711 Numbers n such that [sum_i=1..r (p(i)^2)]/r = c^2. p(i) prime divisors of n, c integer.
 * @author Gregory Morse
 */
public class A144711 extends Sequence1 {

  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      final Z[] primes = Jaguar.factor(++mN).toZArray();
      Z sum = Z.ZERO;
      for (final Z p : primes) {
        sum = sum.add(p.square());
      }
      if (sum.mod(primes.length) == 0 && sum.divide(primes.length).isSquare()) {
        return Z.valueOf(mN);
      }
    }
  }
}
