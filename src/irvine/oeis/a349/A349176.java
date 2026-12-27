package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A349176 Odd numbers k for which gcd(k, A003961(k)) = gcd(sigma(k), A003961(k)) &gt; 1, where A003961(n) is fully multiplicative with a(prime(k)) = prime(k+1), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A349176 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349176() {
    super(1, 1, new A003961(), (n, t) -> {
      if ((n & 1) == 0) {
        return false;
      }
      final Z g = t.gcd(n);
      final Z h = t.gcd(Functions.SIGMA1.z(n));
      return !g.isOne() && g.equals(h);
    });
  }
}
