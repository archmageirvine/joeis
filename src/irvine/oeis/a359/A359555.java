package irvine.oeis.a359;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A359555 Primes p such that (p-2)^2 + 2 is also prime.
 * @author Gregory Morse
 */
public class A359555 extends FilterSequence {

  /** Construct the sequence. */
  public A359555() {
    super(1, new A000040(), n -> n.subtract(2).square().add(2).isProbablePrime());
  }
}
