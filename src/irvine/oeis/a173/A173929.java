package irvine.oeis.a173;

import irvine.oeis.FilterSequence;

/**
 * A173929 Primes in A173299.
 * @author Gregory Morse
 */
public class A173929 extends FilterSequence {

  /** Construct the sequence. */
  public A173929() {
    super(1, new A173299(), k -> k.isProbablePrime());
  }
}
