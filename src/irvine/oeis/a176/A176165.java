package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A176165 Primes p such that (p-2)/11 is not a prime number.
 * @author Gregory Morse
 */
public class A176165 extends FilterSequence {

  /** Construct the sequence. */
  public A176165() {
    super(1, new A000040(), p -> p.mod(11) != 2 || !p.divide(11).isProbablePrime());
  }
}
