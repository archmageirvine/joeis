package irvine.oeis.a089;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A089441 Primes p such that 16*p+17 is a prime.
 * @author Gregory Morse
 */
public class A089441 extends FilterSequence {

  /** Construct the sequence. */
  public A089441() {
    super(1, new A000040(), p -> p.multiply(16).add(17).isProbablePrime());
  }
}
