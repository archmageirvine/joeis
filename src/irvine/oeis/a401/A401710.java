package irvine.oeis.a401;

import irvine.oeis.a017.A017665;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A401710 a(n) = A017665(n) / A401375(n), where A017665(n) = sigma(n)/gcd(n,sigma(n)), A401375(n) is the largest divisor of sigma(n) coprime with n, and sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A401710 extends PairTransformSequence {

  /** Construct the sequence. */
  public A401710() {
    super(1, new A017665(), new A401375(), (n, u, v) -> u.divide(v));
  }
}
