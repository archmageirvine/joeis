package irvine.oeis.a248;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A248606 Primes p such that (2*p)^3 - 3 is also prime.
 * @author Gregory Morse
 */
public class A248606 extends FilterSequence {

  /** Construct the sequence. */
  public A248606() {
    super(1, new A000040(), n -> n.multiply(2).pow(3).subtract(3).isProbablePrime());
  }
}
