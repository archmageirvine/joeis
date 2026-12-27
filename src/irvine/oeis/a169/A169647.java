package irvine.oeis.a169;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A169647 Primes p such that (p-2)/3 is not a prime number.
 * @author Gregory Morse
 */
public class A169647 extends FilterSequence {

  /** Construct the sequence. */
  public A169647() {
    super(1, new A000040(), p -> p.mod(3) != 2 || !p.divide(3).isProbablePrime());
  }
}
