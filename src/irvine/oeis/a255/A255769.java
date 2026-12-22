package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A255769 Primes p such that there are a prime number of composite numbers less than p.
 * @author Gregory Morse
 */
public class A255769 extends FilterSequence {

  /** Construct the sequence. */
  public A255769() {
    super(1, new A000040(), n -> n.subtract(Functions.PRIME_PI.z(n)).subtract(1).isProbablePrime());
  }
}
