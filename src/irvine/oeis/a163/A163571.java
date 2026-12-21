package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A163571 Primes p such that p^8-8 is also prime.
 * @author Gregory Morse
 */
public class A163571 extends FilterSequence {

  /** Construct the sequence. */
  public A163571() {
    super(1, new A000040(), n -> n.pow(8).subtract(8).isProbablePrime());
  }
}
