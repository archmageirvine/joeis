package irvine.oeis.a350;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A350676 Primes p such that p^2 + 2*p + 4 is prime.
 * @author Gregory Morse
 */
public class A350676 extends FilterSequence {

  /** Construct the sequence. */
  public A350676() {
    super(1, new A000040(), k -> k.square().add(k.multiply(2)).add(4).isPrime());
  }
}
