package irvine.oeis.a126;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A126961 Primes p such that (3p)^2 + 2 is not prime.
 * @author Gregory Morse
 */
public class A126961 extends FilterSequence {

  /** Construct the sequence. */
  public A126961() {
    super(1, new A000040(), n -> !n.multiply(3).square().add(2).isProbablePrime());
  }
}
