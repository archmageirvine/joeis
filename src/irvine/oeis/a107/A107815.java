package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A107815 Primes p such that sigma(k) = phi(prime(k)-1), where p = prime(k).
 * @author Gregory Morse
 */
public class A107815 extends FilterSequence {

  /** Construct the sequence. */
  public A107815() {
    super(1, new A000040(), (k, n) -> Functions.SIGMA1.z(k).equals(Functions.PHI.z(n.subtract(1))));
  }
}
