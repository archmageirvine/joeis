package irvine.oeis.a213;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A213078 Primes p such that 2p^2-1 and 3p^2-2 are also prime.
 * @author Gregory Morse
 */
public class A213078 extends FilterSequence {

  /** Construct the sequence. */
  public A213078() {
    super(1, new A000040(), n ->
      n.square().multiply(2).subtract(1).isProbablePrime() && n.square().multiply(3)
        .subtract(2).isProbablePrime());
  }
}
