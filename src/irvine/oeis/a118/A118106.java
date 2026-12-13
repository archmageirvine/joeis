package irvine.oeis.a118;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A118106 Period of the vector sequence d(n)^k mod n for k=1,2,3,..., where d(n) is the vector of divisors of n.
 * @author Gregory Morse
 */
public class A118106 extends LambdaSequence {

  /** Construct the sequence. */
  public A118106() {
    super(1, A118106::period);
  }

  private static Z period(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    Z order = Z.ONE;
    for (final Z p : primes) {
      final Z modulus = p.pow(fs.getExponent(p));
      for (final Z q : primes) {
        if (!p.equals(q)) {
          order = order.lcm(Functions.ORDER.z(modulus, q));
        }
      }
    }
    return order;
  }
}
