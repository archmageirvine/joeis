package irvine.oeis.a308;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A308269 Primes p such that 2*p^2 + 2*p - 9 is prime.
 * @author Gregory Morse
 */
public class A308269 extends FilterSequence {

  /** Construct the sequence. */
  public A308269() {
    super(1, new A000040(), k -> k.square().multiply(2).add(k.multiply(2)).subtract(9).isPrime());
  }
}
