package irvine.oeis.a140;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A140551 Primes p such that neither |p - 30| nor |p + 30| is prime.
 * @author Gregory Morse
 */
public class A140551 extends FilterSequence {

  /** Construct the sequence. */
  public A140551() {
    super(1, new A000040(), p -> !p.subtract(30).abs().isProbablePrime() && !p.add(30).isProbablePrime());
  }
}
