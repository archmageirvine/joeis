package irvine.oeis.a092;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A092402 Primes of the form p+8 where p is a prime.
 * @author Gregory Morse
 */
public class A092402 extends FilterSequence {

  /** Construct the sequence. */
  public A092402() {
    super(1, new A000040().skip(4), n -> n.subtract(8).isProbablePrime());
  }
}
