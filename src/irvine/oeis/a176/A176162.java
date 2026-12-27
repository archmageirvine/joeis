package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A176162 Primes p such that (p-2)/5 is not a prime number.
 * @author Gregory Morse
 */
public class A176162 extends FilterSequence {

  /** Construct the sequence. */
  public A176162() {
    super(1, new A000040(), p -> p.mod(5) != 2 || !p.divide(5).isProbablePrime());
  }
}
