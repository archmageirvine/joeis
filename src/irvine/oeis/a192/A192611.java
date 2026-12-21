package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A192611 Primes prime(k) such that prime(k)*k+1 is also prime.
 * @author Gregory Morse
 */
public class A192611 extends FilterSequence {

  /** Construct the sequence. */
  public A192611() {
    super(1, new A000040(), n -> n.multiply(Functions.PRIME_PI.z(n)).add(1).isProbablePrime());
  }
}
