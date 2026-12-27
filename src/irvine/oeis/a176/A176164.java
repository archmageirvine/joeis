package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A176164 Primes p such that (p-2)/7 is not a prime number.
 * @author Gregory Morse
 */
public class A176164 extends FilterSequence {

  /** Construct the sequence. */
  public A176164() {
    super(1, new A000040(), p -> p.mod(7) != 2 || !p.divide(7).isProbablePrime());
  }
}
