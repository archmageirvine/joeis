package irvine.oeis.a127;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A127487 Primes p such that 6p - 31 and 6p + 31 are also primes.
 * @author Gregory Morse
 */
public class A127487 extends FilterSequence {

  /** Construct the sequence. */
  public A127487() {
    super(1, new A000040(), p -> p.multiply(6).subtract(31).abs().isProbablePrime() && p.multiply(6).add(31).isProbablePrime());
  }
}
