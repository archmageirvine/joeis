package irvine.oeis.a246;

import irvine.oeis.FilterSequence;

/**
 * A246874 Primes p such that p - m^2, m = 2, 4, 6, 8, are all (positive) primes.
 * @author Gregory Morse
 */
public class A246874 extends FilterSequence {

  /** Construct the sequence. */
  public A246874() {
    super(1, new A246873(), p -> p.subtract(64).isProbablePrime());
  }
}
