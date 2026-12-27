package irvine.oeis.a152;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A152912 Primes p such that 2*p^2-1 is not prime.
 * @author Gregory Morse
 */
public class A152912 extends FilterSequence {

  /** Construct the sequence. */
  public A152912() {
    super(1, new A000040(), n -> !n.square().multiply(2).subtract(1).isProbablePrime());
  }
}
