package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003961;

/**
 * A372566 Numbers k such that k, sigma(k) and A003961(k) have a common divisor larger than 1, where A003961(n) is fully multiplicative function with a(prime(i)) = prime(i+1).
 * @author Gregory Morse
 */
public class A372566 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372566() {
    super(1, 1, new A003961(), (k, s) -> !s.gcd(Z.valueOf(k)).gcd(Functions.SIGMA1.z(k)).isOne());
  }
}
