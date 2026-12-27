package irvine.oeis.a126;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126080 a(n) = number of positive integers &lt; n that are coprime to exactly one prime divisor of n.
 * @author Gregory Morse
 */
public class A126080 extends LambdaSequence {

  /** Construct the sequence. */
  public A126080() {
    super(1, n -> {
      // All prime factors except one must divide the number.
      final Z[] primes = Jaguar.factor(n).toZArray();
      Z m = Z.valueOf(n);
      Z s = Z.ZERO;
      for (final Z p : primes) {
        m = m.divide(p);
        s = s.add(p.subtract(1));
      }
      return m.multiply(s);
    });
  }
}
