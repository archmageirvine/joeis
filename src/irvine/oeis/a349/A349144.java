package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A349144 Numbers k for which A342671(k) [= gcd(sigma(k), A003961(k))] and A349161(k) [= A003961(k)/A342671(k)] are relatively prime, where A003961(n) is fully multiplicative with a(prime(k)) = prime(k+1), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A349144 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349144() {
    super(1, 1, new A003961(), (n, t) -> {
      final Z g = t.gcd(Functions.SIGMA1.z(n));
      return g.gcd(t.divide(g)).isOne();
    });
  }
}
