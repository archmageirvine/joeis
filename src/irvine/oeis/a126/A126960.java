package irvine.oeis.a126;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A126960 Primes p such that (3p)^2 + 2 is prime.
 * @author Gregory Morse
 */
public class A126960 extends FilterSequence {

  /** Construct the sequence. */
  public A126960() {
    super(1, new A000040(), k -> k.multiply(3).square().add(2).isPrime());
  }
}
