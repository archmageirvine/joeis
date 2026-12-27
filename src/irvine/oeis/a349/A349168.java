package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A349168 Numbers k such that sigma(k) and A003961(k) share a prime power divisor that is not a unitary divisor of A003961(k). Here A003961(n) is fully multiplicative function with a(prime(k)) = prime(k+1).
 * @author Gregory Morse
 */
public class A349168 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349168() {
    super(1, 1, new A003961(), (n, t) -> {
      final Z g = t.gcd(Functions.SIGMA1.z(n));
      return !g.gcd(t.divide(g)).isOne();
    });
  }
}
