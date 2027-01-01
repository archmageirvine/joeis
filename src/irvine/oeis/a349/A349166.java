package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A349166 Numbers k such that sigma(k) and A003961(k) share a prime factor, where A003961(n) is fully multiplicative function with a(prime(k)) = prime(k+1).
 * @author Gregory Morse
 */
public class A349166 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349166() {
    super(1, 1, new A003961(), (k, s) -> !s.gcd(Functions.SIGMA1.z(k)).isOne());
  }
}
