package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154431 Primes p such that 5p^2 - p + 1 is prime.
 * @author Gregory Morse
 */
public class A154431 extends FilterSequence {

  /** Construct the sequence. */
  public A154431() {
    super(1, new A000040(), k -> k.square().multiply(5).subtract(k).add(1).isPrime());
  }
}
