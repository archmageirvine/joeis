package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A379477 Numbers k such that A003961(k)-2k and A003961(k)-sigma(k) have a common divisor &gt; 1, where A003961 is fully multiplicative with a(prime(i)) = prime(i+1), and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A379477 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A379477() {
    super(1, 1, new A003961(), (k, s) -> s.subtract(2L * k).gcd(s.subtract(Functions.SIGMA1.z(k))).compareTo(Z.ONE) > 0);
  }
}
