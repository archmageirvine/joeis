package irvine.oeis.a378;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A378146 Primes p such that 16*p^4 + 1 is prime.
 * @author Gregory Morse
 */
public class A378146 extends FilterSequence {

  /** Construct the sequence. */
  public A378146() {
    super(1, new A000040(), k -> k.pow(4).multiply(16).add(1).isPrime());
  }
}
