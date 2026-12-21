package irvine.oeis.a157;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A157950 Primes p such that p^8 + 2^8 is prime.
 * @author Gregory Morse
 */
public class A157950 extends FilterSequence {

  /** Construct the sequence. */
  public A157950() {
    super(1, new A000040(), p -> p.pow(8).add(256).isProbablePrime());
  }
}
