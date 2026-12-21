package irvine.oeis.a378;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A378702 Primes p such that 256*p^8 + 1 is prime.
 * @author Gregory Morse
 */
public class A378702 extends FilterSequence {

  /** Construct the sequence. */
  public A378702() {
    super(1, new A000040(), p -> p.multiply2().pow(8).add(1).isProbablePrime());
  }
}
